package edu.technischools.java.springboot.exam.dto;

import java.time.LocalDateTime;

// Gotowe – nie modyfikuj.
public class ErrorResponse {
  private final int status;
  private final String message;
  private final LocalDateTime timestamp = LocalDateTime.now();

  public ErrorResponse(int status, String message) {
    this.status = status;
    this.message = message;
  }

  public int getStatus() {
    return status;
  }

  public String getMessage() {
    return message;
  }

  public LocalDateTime getTimestamp() {
    return timestamp;
  }
}
