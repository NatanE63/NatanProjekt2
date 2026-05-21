package edu.technischools.java.springboot.exam.service;

import edu.technischools.java.springboot.exam.exception.BookNotFoundException;
import edu.technischools.java.springboot.exam.model.Book;
import edu.technischools.java.springboot.exam.repository.BookRepository;
import org.springframework.stereotype.Service;

import java.util.List;

/*
 * [ZADANIE 6 – 4 pkt]
 *
 * Serwis zarządzający książkami.
 * (a) Brakuje adnotacji rejestrującej tę klasę jako serwis Spring.
 * (b) Uzupełnij metodę getById – rzuć BookNotFoundException jeśli
 *     repozytorium nie zwróciło wartości. Użyj Optional.
 * (c) Uzupełnij metodę updateAvailability – pobierz książkę (użyj getById),
 *     zmień jej pole available i zapisz w repozytorium.
 * (d) Uzupełnij metodę findByAuthor – deleguj do repozytorium.
 */
@Service
public class BookService {

  private final BookRepository bookRepository;

  public BookService(BookRepository bookRepository) {
    this.bookRepository = bookRepository;
  }

  public List<Book> getAll() {
    return bookRepository.findAll();
  }

  public Book getById(Long id) {
    return bookRepository.findById(id)
        .orElseThrow(() -> new BookNotFoundException(id));
  }

  public Book save(Book book) {
    return bookRepository.save(book);
  }

  public Book updateAvailability(Long id, boolean available) {
    Book book = getById(id);
    book.setAvailable(available);
    return bookRepository.save(book);
  }

  public List<Book> findByAuthor(String author) {
    return bookRepository.findByAuthor(author);
  }

  public List<Book> findAvailable() {
    return bookRepository.findByAvailable(true);
  }

  public void delete(Long id) {
    getById(id); // rzuci wyjątek jeśli nie istnieje
    bookRepository.deleteById(id);
  }
}
