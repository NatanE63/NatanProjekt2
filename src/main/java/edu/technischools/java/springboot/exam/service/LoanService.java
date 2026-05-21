package edu.technischools.java.springboot.exam.service;

import edu.technischools.java.springboot.exam.exception.BookNotAvailableException;
import edu.technischools.java.springboot.exam.exception.BookNotFoundException;
import edu.technischools.java.springboot.exam.model.Book;
import edu.technischools.java.springboot.exam.model.Loan;
import edu.technischools.java.springboot.exam.repository.LoanRepository;
import edu.technischools.java.springboot.exam.scope.LoanCart;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

/*
 * [ZADANIE 7 – 4 pkt]
 *
 * Serwis obsługujący wypożyczenia.
 * (a) Brakuje adnotacji warstwy serwisowej.
 * (b) Uzupełnij metodę borrowBook:
 *       - sprawdź czy książka jest dostępna (book.getAvailable()),
 *         jeśli nie – rzuć BookNotAvailableException
 *       - utwórz obiekt Loan i zapisz go przez loanRepository
 *       - oznacz książkę jako niedostępną (bookService.updateAvailability)
 *       - dodaj tytuł do loanCart (loanCart.add)
 *       - zwróć zapisany Loan
 * (c) Uzupełnij metodę returnBook:
 *       - znajdź aktywne wypożyczenie przez loanRepository.findActiveByBook(bookId)
 *         (rzuć BookNotFoundException jeśli brak aktywnego wypożyczenia)
 *       - ustaw datę zwrotu na dziś i zapisz
 *       - oznacz książkę jako dostępną
 *       - zwróć zaktualizowany Loan
 * (d) Uzupełnij getActiveLoans – zwróć wszystkie wypożyczenia bez daty zwrotu.
 *     Użyj JPQL lub metody derived query (musisz samemu dopisać odpowiednią
 *     metodę do LoanRepository).
 */
@Service
public class LoanService {

  private final LoanRepository loanRepository;
  private final BookService bookService;
  private final LoanCart loanCart;       // scope SESSION – koszyk bieżącej sesji

  public LoanService(LoanRepository loanRepository,
                     BookService bookService,
                     LoanCart loanCart) {
    this.loanRepository = loanRepository;
    this.bookService = bookService;
    this.loanCart = loanCart;
  }

  public Loan borrowBook(Long bookId, String borrowerName) {
    Book book = bookService.getById(bookId);
    if (!book.getAvailable()) {
      throw new BookNotAvailableException(bookId);
    }
    Loan loan = loanRepository.save(new Loan(borrowerName, book));
    bookService.updateAvailability(bookId, false);
    loanCart.add(book.getTitle());
    return loan;
  }

  public Loan returnBook(Long bookId) {
    Loan loan = loanRepository.findActiveByBook(bookId)
        .orElseThrow(() -> new BookNotFoundException(bookId));
    loan.setReturnDate(LocalDate.now());
    bookService.updateAvailability(bookId, true);
    return loanRepository.save(loan);
  }

  public List<Loan> getActiveLoans() {
    return loanRepository.findByReturnDateIsNull();
  }

  public List<Loan> getAll() {
    return loanRepository.findAll();
  }

  /**
   * Zwraca tytuły wypożyczone w bieżącej sesji (z LoanCart).
   */
  public List<String> getCart() {
    return loanCart.getTitles();
  }
}
