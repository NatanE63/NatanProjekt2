package edu.technischools.java.springboot.exam.repository;

import edu.technischools.java.springboot.exam.model.Loan;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface LoanRepository extends JpaRepository<Loan, Long> {

  @Query("SELECT l FROM Loan l WHERE l.book.id = :bookId AND l.returnedAt IS NULL")
  Optional<Loan> findActiveByBook(@Param("bookId") Long bookId);

  List<Loan> findByReturnedAtIsNull();

  List<Loan> findByReturnedAtIsNullAndDueDateBefore(LocalDate date);
}
