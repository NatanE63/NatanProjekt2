package edu.technischools.java.springboot.exam.model;

import jakarta.persistence.*;

/*
 * [ZADANIE 1 – 3 pkt]
 *
 * Klasa reprezentuje książkę w bibliotece.
 * Brakuje adnotacji niezbędnych do zmapowania jej jako encji JPA.
 * Uzupełnij je.
 */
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

  @Column(nullable = false)
  private Integer year;

  @Column(nullable = false)
  private Boolean available = true;

  public Book() {
  }

  public Book(String title, String author, Integer year) {
    this.title = title;
    this.author = author;
    this.year = year;
    this.available = true;
  }

  public Long getId() {
    return id;
  }

  public String getTitle() {
    return title;
  }

  public String getAuthor() {
    return author;
  }

  public Integer getYear() {
    return year;
  }

  public Boolean getAvailable() {
    return available;
  }

  public void setId(Long id) {
    this.id = id;
  }

  public void setTitle(String title) {
    this.title = title;
  }

  public void setAuthor(String author) {
    this.author = author;
  }

  public void setYear(Integer year) {
    this.year = year;
  }

  public void setAvailable(Boolean a) {
    this.available = a;
  }
}
