package edu.technischools.java.springboot.exam.repository;

import edu.technischools.java.springboot.exam.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

/*
 * [ZADANIE 3a – 2 pkt]
 *
 * Repozytorium dla encji Book.
 * (a) Uzupełnij deklarację – interfejs powinien rozszerzać właściwy
 *     interfejs Spring Data JPA sparametryzowany typem encji i kluczem.
 * (b) Zadeklaruj dwie metody zapytań (bez implementacji):
 *       - wyszukiwanie po autorze
 *       - wyszukiwanie wszystkich dostępnych książek (pole available = true/false)
 *     Spring Data wygeneruje implementacje na podstawie nazw metod.
 */
public interface BookRepository extends JpaRepository<Book, Long> {

  // metoda (b1): po autorze
  List<Book> findByAuthor(String author);

  // metoda (b2): po dostępności
  List<Book> findByAvailable(Boolean available);

}
