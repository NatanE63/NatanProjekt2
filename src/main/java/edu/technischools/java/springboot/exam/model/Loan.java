package edu.technischools.java.springboot.exam.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "loans")
public class Loan {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(nullable = false)
  private String borrowedBy;

  @Column(nullable = false)
  private LocalDate borrowedAt;

  private LocalDate dueDate;

  private LocalDate returnedAt;

  @ManyToOne
  @JoinColumn(name = "book_id")
  private Book book;

  public Loan() {
  }

  public Loan(String borrowedBy, Book book, int daysToReturn) {
    this.borrowedBy = borrowedBy;
    this.book = book;
    this.borrowedAt = LocalDate.now();
    this.dueDate = LocalDate.now().plusDays(daysToReturn);
  }

  public Long getId() { return id; }
  public String getBorrowedBy() { return borrowedBy; }
  public LocalDate getBorrowedAt() { return borrowedAt; }
  public LocalDate getDueDate() { return dueDate; }
  public LocalDate getReturnedAt() { return returnedAt; }
  public Book getBook() { return book; }

  public void setId(Long id) { this.id = id; }
  public void setBorrowedBy(String borrowedBy) { this.borrowedBy = borrowedBy; }
  public void setBorrowedAt(LocalDate borrowedAt) { this.borrowedAt = borrowedAt; }
  public void setDueDate(LocalDate dueDate) { this.dueDate = dueDate; }
  public void setReturnedAt(LocalDate returnedAt) { this.returnedAt = returnedAt; }
  public void setBook(Book book) { this.book = book; }
}
