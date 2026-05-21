package edu.technischools.java.springboot.exam.repository;

import edu.technischools.java.springboot.exam.model.Loan;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

/*
 * [ZADANIE 3b – 2 pkt]
 *
 * Repozytorium dla encji Loan.
 * (a) Uzupełnij deklarację (analogicznie do BookRepository).
 * (b) Zadeklaruj metodę findActiveByBook która zwraca aktywne wypożyczenie
 *     dla danej książki (returnDate IS NULL). Użyj adnotacji @Query z JPQL:
 *
 *       SELECT l FROM Loan l WHERE l.book.id = :bookId AND l.returnDate IS NULL
 *
 *     Metoda powinna zwracać Optional<Loan>.
 */
public interface LoanRepository extends JpaRepository<Loan, Long> {

  // metoda (b): findActiveByBook
  @Query("SELECT l FROM Loan l WHERE l.book.id = :bookId AND l.returnDate IS NULL")
  Optional<Loan> findActiveByBook(@Param("bookId") Long bookId);

  List<Loan> findByReturnDateIsNull();

}
