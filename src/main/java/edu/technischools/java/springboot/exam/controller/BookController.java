package edu.technischools.java.springboot.exam.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import edu.technischools.java.springboot.exam.model.Book;
import edu.technischools.java.springboot.exam.service.BookService;

import java.util.List;

/*
 * [ZADANIE 10 – 4 pkt]
 *
 * Kontroler REST dla zasobu /books.
 * Adnotacje @RestController i @RequestMapping są już dodane.
 *
 * Uzupełnij zwracane ResponseEntity we wszystkich metodach:
 *   - GET  /books              → 200, lista książek
 *   - GET  /books/{id}         → 200, pojedyncza książka
 *   - GET  /books/available    → 200, lista dostępnych
 *   - POST /books              → 201, zapisana książka
 *   - PUT  /books/{id}/borrow  → 200, zaktualizowana książka (available=false)
 *   - DELETE /books/{id}       → 204, brak ciała
 *
 * Błędy (404, 409, 500) obsługuje GlobalExceptionHandler – nie musisz
 * ich obsługiwać tutaj.
 */
@RestController
@RequestMapping("/books")
public class BookController {

    private final BookService bookService;

    public BookController(BookService bookService) {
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

    @PostMapping
    public ResponseEntity<Book> create(@RequestBody Book book) {
        return ResponseEntity.status(201).body(bookService.save(book));
    }

    @PutMapping("/{id}/availability")
    public ResponseEntity<Book> setAvailability(@PathVariable Long id,
                                                @RequestParam boolean available) {
        return ResponseEntity.ok(bookService.updateAvailability(id, available));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        bookService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
