package edu.technischools.java.springboot.exam.service;

import edu.technischools.java.springboot.exam.exception.BookNotFoundException;
import edu.technischools.java.springboot.exam.model.Book;
import edu.technischools.java.springboot.exam.repository.BookRepository;
import org.springframework.stereotype.Service;

import java.util.List;

// Singleton scope (default) — one shared instance manages all book operations
@Service
public class BookServiceImpl implements IBookService {

  private final BookRepository bookRepository;

  public BookServiceImpl(BookRepository bookRepository) {
    this.bookRepository = bookRepository;
  }

  @Override
  public List<Book> getAll() {
    return bookRepository.findAll();
  }

  @Override
  public Book getById(Long id) {
    return bookRepository.findById(id)
        .orElseThrow(() -> new BookNotFoundException(id));
  }

  @Override
  public Book save(Book book) {
    return bookRepository.save(book);
  }

  @Override
  public Book update(Long id, Book data) {
    Book book = getById(id);
    book.setTitle(data.getTitle());
    book.setAuthor(data.getAuthor());
    book.setIsbn(data.getIsbn());
    return bookRepository.save(book);
  }

  @Override
  public Book updateAvailability(Long id, boolean available) {
    Book book = getById(id);
    book.setAvailable(available);
    return bookRepository.save(book);
  }

  @Override
  public List<Book> findByAuthor(String author) {
    return bookRepository.findByAuthor(author);
  }

  @Override
  public List<Book> findAvailable() {
    return bookRepository.findByAvailable(true);
  }

  @Override
  public void delete(Long id) {
    getById(id);
    bookRepository.deleteById(id);
  }
}
