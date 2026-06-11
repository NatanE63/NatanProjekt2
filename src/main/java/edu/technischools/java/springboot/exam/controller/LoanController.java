package edu.technischools.java.springboot.exam.controller;

import edu.technischools.java.springboot.exam.model.BorrowRequest;
import edu.technischools.java.springboot.exam.model.Loan;
import edu.technischools.java.springboot.exam.service.ILoanService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/loans")
public class LoanController {

  private final ILoanService loanService;

  public LoanController(ILoanService loanService) {
    this.loanService = loanService;
  }

  @GetMapping
  public ResponseEntity<List<Loan>> getAll() {
    return ResponseEntity.ok(loanService.getAll());
  }

  @GetMapping("/{id}")
  public ResponseEntity<Loan> getById(@PathVariable Long id) {
    return ResponseEntity.ok(loanService.getById(id));
  }

  @GetMapping("/overdue")
  public ResponseEntity<List<Loan>> getOverdue() {
    return ResponseEntity.ok(loanService.findOverdue());
  }

  @GetMapping("/active")
  public ResponseEntity<List<Loan>> getActive() {
    return ResponseEntity.ok(loanService.getActiveLoans());
  }

  @GetMapping("/cart")
  public ResponseEntity<List<String>> getSessionCart() {
    return ResponseEntity.ok(loanService.getCart());
  }

  @PostMapping
  public ResponseEntity<Loan> borrow(@RequestBody BorrowRequest request) {
    return ResponseEntity.status(201).body(
        loanService.borrowBook(request.getBookId(), request.getBorrowedBy(), request.getDaysToReturn()));
  }

  @PutMapping("/{id}/return")
  public ResponseEntity<Loan> returnBook(@PathVariable Long id) {
    return ResponseEntity.ok(loanService.returnBook(id));
  }
}
