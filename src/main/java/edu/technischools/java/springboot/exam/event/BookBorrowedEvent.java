package edu.technischools.java.springboot.exam.event;

import edu.technischools.java.springboot.exam.model.Loan;
import org.springframework.context.ApplicationEvent;

public class BookBorrowedEvent extends ApplicationEvent {

  private final Loan loan;

  public BookBorrowedEvent(Object source, Loan loan) {
    super(source);
    this.loan = loan;
  }

  public Loan getLoan() {
    return loan;
  }
}
