package edu.technischools.java.springboot.exam.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import edu.technischools.java.springboot.exam.dto.ErrorResponse;

/*
 * [ZADANIE 5 – 3 pkt]
 *
 * Globalny handler wyjątków.
 * (a) Brakuje adnotacji nad klasą – bez niej Spring nie zastosuje
 *     tych handlerów globalnie dla wszystkich kontrolerów.
 *
 * (b) Uzupełnij ciała obu metod – każda powinna zwrócić ResponseEntity
 *     z odpowiednim statusem HTTP i obiektem ErrorResponse jako ciałem.
 *
 * (c) Dopisz metodę obsługującą BookNotAvailableException
 *     ze statusem 409 CONFLICT.
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

  @ExceptionHandler(BookNotFoundException.class)
  public ResponseEntity<ErrorResponse> handleNotFound(BookNotFoundException ex) {
    return ResponseEntity.status(404).body(new ErrorResponse(404, ex.getMessage()));
  }

  @ExceptionHandler(BookNotAvailableException.class)
  public ResponseEntity<ErrorResponse> handleNotAvailable(BookNotAvailableException ex) {
    return ResponseEntity.status(409).body(new ErrorResponse(409, ex.getMessage()));
  }

  @ExceptionHandler(Exception.class)
  public ResponseEntity<ErrorResponse> handleGeneral(Exception ex) {
    return ResponseEntity.status(500).body(new ErrorResponse(500, ex.getMessage()));
  }

}
