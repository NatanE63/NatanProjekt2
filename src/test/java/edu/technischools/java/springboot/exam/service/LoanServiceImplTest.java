package edu.technischools.java.springboot.exam.service;

import edu.technischools.java.springboot.exam.event.BookBorrowedEvent;
import edu.technischools.java.springboot.exam.event.BookBorrowedEventListener;
import edu.technischools.java.springboot.exam.exception.BookNotAvailableException;
import edu.technischools.java.springboot.exam.model.Book;
import edu.technischools.java.springboot.exam.model.Loan;
import edu.technischools.java.springboot.exam.repository.BookRepository;
import edu.technischools.java.springboot.exam.repository.LoanRepository;
import edu.technischools.java.springboot.exam.scope.LoanCart;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.context.ApplicationEventPublisher;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class LoanServiceImplTest {

  @Mock
  private LoanRepository loanRepository;
  @Mock
  private IBookService bookService;
  @Mock
  private LoanCart loanCart;
  @Mock
  private ApplicationEventPublisher eventPublisher;
  @Mock
  private BookRepository bookRepository;

  private LoanServiceImpl loanService;

  @BeforeEach
  void setUp() {
    loanService = new LoanServiceImpl(loanRepository, bookService, loanCart, eventPublisher);
  }

  @Test
  void should_returnLoan_when_bookIsAvailable() {
    Book book = new Book("Solaris", "Lem", "9780156837507");
    book.setAvailable(true);
    when(bookService.getById(1L)).thenReturn(book);
    Loan savedLoan = new Loan("Jan Kowalski", book, 14);
    when(loanRepository.save(any(Loan.class))).thenReturn(savedLoan);

    Loan result = loanService.borrowBook(1L, "Jan Kowalski", 14);

    assertThat(result).isNotNull();
    assertThat(result.getBorrowedBy()).isEqualTo("Jan Kowalski");
    verify(loanRepository).save(any(Loan.class));
  }

  @Test
  void should_throwException_when_bookAlreadyBorrowed() {
    Book book = new Book("Dune", "Herbert", "9780441013593");
    book.setAvailable(false);
    when(bookService.getById(2L)).thenReturn(book);

    assertThatThrownBy(() -> loanService.borrowBook(2L, "Anna Nowak", 14))
        .isInstanceOf(BookNotAvailableException.class);

    verify(loanRepository, never()).save(any());
  }

  @Test
  void should_markBookAsAvailable_when_returned() {
    Book book = new Book("1984", "Orwell", "9780451524935");
    book.setAvailable(false);
    Loan loan = new Loan("Jan Kowalski", book, 14);
    when(loanRepository.findById(1L)).thenReturn(Optional.of(loan));
    when(loanRepository.save(any(Loan.class))).thenReturn(loan);

    loanService.returnBook(1L);

    verify(bookService).updateAvailability(book.getId(), true);
    assertThat(loan.getReturnedAt()).isEqualTo(LocalDate.now());
  }

  @Test
  void should_returnOverdueLoans_when_dueDatePassed() {
    Book book = new Book("Brave New World", "Huxley", "9780060850524");
    Loan overdueLoan = new Loan("Piotr Wiśniewski", book, 14);
    overdueLoan.setDueDate(LocalDate.now().minusDays(1));
    when(loanRepository.findByReturnedAtIsNullAndDueDateBefore(any(LocalDate.class)))
        .thenReturn(List.of(overdueLoan));

    List<Loan> result = loanService.findOverdue();

    assertThat(result).hasSize(1);
    assertThat(result.get(0).getDueDate()).isBefore(LocalDate.now());
  }

  @Test
  void should_incrementBorrowCount_when_borrowed() {
    Book book = new Book("Master and Margarita", "Bulgakov", "9780679760801");
    book.setBorrowCount(0);
    Loan loan = new Loan("Maria Kowalska", book, 14);
    BookBorrowedEvent event = new BookBorrowedEvent(this, loan);

    BookBorrowedEventListener listener = new BookBorrowedEventListener(bookRepository);
    when(bookRepository.save(any(Book.class))).thenReturn(book);

    listener.onBookBorrowed(event);

    assertThat(book.getBorrowCount()).isEqualTo(1);
    verify(bookRepository).save(book);
  }
}
