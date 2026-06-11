package edu.technischools.java.springboot.exam.service;

import edu.technischools.java.springboot.exam.model.Loan;
import java.util.List;

public interface ILoanService {
  Loan borrowBook(Long bookId, String borrowedBy, int daysToReturn);
  Loan returnBook(Long loanId);
  List<Loan> findOverdue();
  List<Loan> getAll();
  Loan getById(Long id);
  List<Loan> getActiveLoans();
  List<String> getCart();
}
