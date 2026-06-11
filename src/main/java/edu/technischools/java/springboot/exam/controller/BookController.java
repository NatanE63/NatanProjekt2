package edu.technischools.java.springboot.exam.controller;

import edu.technischools.java.springboot.exam.model.Book;
import edu.technischools.java.springboot.exam.service.IBookService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/books")
public class BookController {

  private final IBookService bookService;

  public BookController(IBookService bookService) {
    this.bookService = bookService;
  }

  @GetMapping
  public ResponseEntity<List<Book>> getAll() {
    return ResponseEntity.ok(bookService.getAll());
  }

  @GetMapping("/{id}")
  public ResponseEntity<Book> getById(@PathVariable Long id) {
    return ResponseEntity.ok(bookService.getById(id));
  }

  @GetMapping("/available")
  public ResponseEntity<List<Book>> getAvailable() {
    return ResponseEntity.ok(bookService.findAvailable());
  }

  @GetMapping("/search")
  public ResponseEntity<List<Book>> search(@RequestParam String author) {
    return ResponseEntity.ok(bookService.findByAuthor(author));
  }

  @PostMapping
  public ResponseEntity<Book> create(@RequestBody Book book) {
    return ResponseEntity.status(201).body(bookService.save(book));
  }

  @PutMapping("/{id}")
  public ResponseEntity<Book> update(@PathVariable Long id, @RequestBody Book book) {
    return ResponseEntity.ok(bookService.update(id, book));
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> delete(@PathVariable Long id) {
    bookService.delete(id);
    return ResponseEntity.noContent().build();
  }
}
