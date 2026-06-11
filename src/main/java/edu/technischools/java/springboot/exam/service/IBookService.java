package edu.technischools.java.springboot.exam.service;

import edu.technischools.java.springboot.exam.model.Book;
import java.util.List;

public interface IBookService {
  List<Book> getAll();
  Book getById(Long id);
  Book save(Book book);
  Book update(Long id, Book book);
  Book updateAvailability(Long id, boolean available);
  List<Book> findByAuthor(String author);
  List<Book> findAvailable();
  void delete(Long id);
}
