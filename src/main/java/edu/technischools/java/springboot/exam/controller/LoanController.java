package edu.technischools.java.springboot.exam.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import edu.technischools.java.springboot.exam.model.Loan;
import edu.technischools.java.springboot.exam.service.LoanService;

import java.util.List;

/*
 * [ZADANIE 11 – 3 pkt]
 *
 * Kontroler REST dla wypożyczeń.
 *
 * Uzupełnij zwracane ResponseEntity:
 *   - POST /loans/borrow?bookId=&borrowerName=  → 201, nowy Loan
 *   - POST /loans/return?bookId=               → 200, zaktualizowany Loan
 *   - GET  /loans                              → 200, wszystkie Loan
 *   - GET  /loans/active                       → 200, aktywne Loan
 *
 * Uzupełnij też metodę getSessionCart – powinna zwrócić 200 z listą tytułów
 * z LoanCart bieżącej sesji. Tytuły pobierz przez loanService.getCart().
 *   - GET  /loans/cart                         → 200, lista tytułów z sesji
 */
@RestController
@RequestMapping("/loans")
public class LoanController {

    private final LoanService loanService;

    public LoanController(LoanService loanService) {
        this.loanService = loanService;
    }

    @PostMapping("/borrow")
    public ResponseEntity<Loan> borrow(@RequestParam Long bookId,
                                       @RequestParam String borrowerName) {
        return ResponseEntity.status(201).body(loanService.borrowBook(bookId, borrowerName));
    }

    @PostMapping("/return")
    public ResponseEntity<Loan> returnBook(@RequestParam Long bookId) {
        return ResponseEntity.ok(loanService.returnBook(bookId));
    }

    @GetMapping
    public ResponseEntity<List<Loan>> getAll() {
        return ResponseEntity.ok(loanService.getAll());
    }

    @GetMapping("/active")
    public ResponseEntity<List<Loan>> getActive() {
        return ResponseEntity.ok(loanService.getActiveLoans());
    }

    @GetMapping("/cart")
    public ResponseEntity<List<String>> getSessionCart() {
        return ResponseEntity.ok(loanService.getCart());
    }
}
