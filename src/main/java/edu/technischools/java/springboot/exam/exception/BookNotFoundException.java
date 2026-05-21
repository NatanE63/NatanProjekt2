package edu.technischools.java.springboot.exam.exception;

/*
 * [ZADANIE 4 – 2 pkt]
 *
 * Dwa wyjątki domenowe używane przez warstwę serwisową.
 * Uzupełnij deklaracje – oba powinny być wyjątkami nieprzechwytywanym (unchecked).
 */

public class BookNotFoundException extends RuntimeException {
  public BookNotFoundException(Long id) {
    super("Nie znaleziono książki o id: " + id);
  }
}
