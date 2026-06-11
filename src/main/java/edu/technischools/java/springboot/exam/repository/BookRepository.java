package edu.technischools.java.springboot.exam.repository;

import edu.technischools.java.springboot.exam.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BookRepository extends JpaRepository<Book, Long> {

  List<Book> findByAuthor(String author);

  List<Book> findByAvailable(Boolean available);
}
