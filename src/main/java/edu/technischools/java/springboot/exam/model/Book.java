package edu.technischools.java.springboot.exam.model;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "books")
public class Book {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(nullable = false)
  private String title;

  @Column(nullable = false)
  private String author;

  @Column(unique = true)
  private String isbn;

  @Column(nullable = false)
  private Boolean available = true;

  private int borrowCount = 0;

  @OneToMany(mappedBy = "book", cascade = CascadeType.ALL, orphanRemoval = true)
  private List<Loan> loans;

  public Book() {
  }

  public Book(String title, String author, String isbn) {
    this.title = title;
    this.author = author;
    this.isbn = isbn;
    this.available = true;
    this.borrowCount = 0;
  }

  public Long getId() { return id; }
  public String getTitle() { return title; }
  public String getAuthor() { return author; }
  public String getIsbn() { return isbn; }
  public Boolean getAvailable() { return available; }
  public int getBorrowCount() { return borrowCount; }
  public List<Loan> getLoans() { return loans; }

  public void setId(Long id) { this.id = id; }
  public void setTitle(String title) { this.title = title; }
  public void setAuthor(String author) { this.author = author; }
  public void setIsbn(String isbn) { this.isbn = isbn; }
  public void setAvailable(Boolean available) { this.available = available; }
  public void setBorrowCount(int borrowCount) { this.borrowCount = borrowCount; }
  public void setLoans(List<Loan> loans) { this.loans = loans; }
}
