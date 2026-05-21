package edu.technischools.java.springboot.exam.exception;

public class BookNotAvailableException extends RuntimeException {
  public BookNotAvailableException(Long bookId) {
    super("Książka o id " + bookId + " jest aktualnie wypożyczona");
  }
}
