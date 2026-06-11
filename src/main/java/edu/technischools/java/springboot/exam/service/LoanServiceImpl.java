package edu.technischools.java.springboot.exam.service;

import edu.technischools.java.springboot.exam.event.BookBorrowedEvent;
import edu.technischools.java.springboot.exam.exception.BookNotAvailableException;
import edu.technischools.java.springboot.exam.exception.BookNotFoundException;
import edu.technischools.java.springboot.exam.model.Book;
import edu.technischools.java.springboot.exam.model.Loan;
import edu.technischools.java.springboot.exam.repository.LoanRepository;
import edu.technischools.java.springboot.exam.scope.LoanCart;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

// Singleton scope (default) — one shared instance handles all loan operations
@Service
public class LoanServiceImpl implements ILoanService {

  private final LoanRepository loanRepository;
  private final IBookService bookService;
  private final LoanCart loanCart;
  private final ApplicationEventPublisher eventPublisher;

  public LoanServiceImpl(LoanRepository loanRepository,
                         IBookService bookService,
                         LoanCart loanCart,
                         ApplicationEventPublisher eventPublisher) {
    this.loanRepository = loanRepository;
    this.bookService = bookService;
    this.loanCart = loanCart;
    this.eventPublisher = eventPublisher;
  }

  @Override
  public Loan borrowBook(Long bookId, String borrowedBy, int daysToReturn) {
    Book book = bookService.getById(bookId);
    if (!book.getAvailable()) {
      throw new BookNotAvailableException(bookId);
    }
    Loan loan = loanRepository.save(new Loan(borrowedBy, book, daysToReturn));
    bookService.updateAvailability(bookId, false);
    loanCart.add(book.getTitle());
    eventPublisher.publishEvent(new BookBorrowedEvent(this, loan));
    return loan;
  }

  @Override
  public Loan returnBook(Long loanId) {
    Loan loan = loanRepository.findById(loanId)
        .orElseThrow(() -> new BookNotFoundException(loanId));
    loan.setReturnedAt(LocalDate.now());
    bookService.updateAvailability(loan.getBook().getId(), true);
    return loanRepository.save(loan);
  }

  @Override
  public List<Loan> findOverdue() {
    return loanRepository.findByReturnedAtIsNullAndDueDateBefore(LocalDate.now());
  }

  @Override
  public List<Loan> getAll() {
    return loanRepository.findAll();
  }

  @Override
  public Loan getById(Long id) {
    return loanRepository.findById(id)
        .orElseThrow(() -> new BookNotFoundException(id));
  }

  @Override
  public List<Loan> getActiveLoans() {
    return loanRepository.findByReturnedAtIsNull();
  }

  @Override
  public List<String> getCart() {
    return loanCart.getTitles();
  }
}
