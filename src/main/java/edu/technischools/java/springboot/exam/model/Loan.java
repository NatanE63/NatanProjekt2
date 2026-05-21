package edu.technischools.java.springboot.exam.model;

import jakarta.persistence.*;

import java.time.LocalDate;

/*
 * [ZADANIE 2 – 3 pkt]
 *
 * Klasa reprezentuje wypożyczenie książki przez czytelnika.
 * Uzupełnij:
 *   (a) adnotacje JPA potrzebne do zmapowania encji (analogicznie do Book)
 *   (b) adnotację relacji – każde wypożyczenie dotyczy dokładnie jednej
 *       książki (relacja wiele-do-jednego); użyj @JoinColumn(name = "book_id")
 */
@Entity
@Table(name = "loans")
public class Loan {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(nullable = false)
  private String borrowerName;

  @Column(nullable = false)
  private LocalDate loanDate;

  private LocalDate returnDate;       // null = jeszcze nie zwrócona

  @ManyToOne
  @JoinColumn(name = "book_id")
  private Book book;

  public Loan() {
  }

  public Loan(String borrowerName, Book book) {
    this.borrowerName = borrowerName;
    this.book = book;
    this.loanDate = LocalDate.now();
  }

  public Long getId() {
    return id;
  }

  public String getBorrowerName() {
    return borrowerName;
  }

  public LocalDate getLoanDate() {
    return loanDate;
  }

  public LocalDate getReturnDate() {
    return returnDate;
  }

  public Book getBook() {
    return book;
  }

  public void setId(Long id) {
    this.id = id;
  }

  public void setBorrowerName(String n) {
    this.borrowerName = n;
  }

  public void setLoanDate(LocalDate d) {
    this.loanDate = d;
  }

  public void setReturnDate(LocalDate d) {
    this.returnDate = d;
  }

  public void setBook(Book book) {
    this.book = book;
  }
}
