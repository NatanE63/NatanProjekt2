package edu.technischools.java.springboot.exam.model;

public class BorrowRequest {

  private Long bookId;
  private String borrowedBy;
  private int daysToReturn = 14;

  public Long getBookId() { return bookId; }
  public String getBorrowedBy() { return borrowedBy; }
  public int getDaysToReturn() { return daysToReturn; }

  public void setBookId(Long bookId) { this.bookId = bookId; }
  public void setBorrowedBy(String borrowedBy) { this.borrowedBy = borrowedBy; }
  public void setDaysToReturn(int daysToReturn) { this.daysToReturn = daysToReturn; }
}
