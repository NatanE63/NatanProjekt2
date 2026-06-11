package edu.technischools.java.springboot.exam;

import edu.technischools.java.springboot.exam.model.Book;
import edu.technischools.java.springboot.exam.repository.BookRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.List;

@SpringBootApplication
public class LibraryApplication {

  public static void main(String[] args) {
    SpringApplication.run(LibraryApplication.class, args);
  }

  @Bean
  public CommandLineRunner loadData(BookRepository bookRepository) {
    return args -> {
      bookRepository.saveAll(List.of(
          new Book("Solaris", "Stanisław Lem", "9780156837507"),
          new Book("Dune", "Frank Herbert", "9780441013593"),
          new Book("1984", "George Orwell", "9780451524935"),
          new Book("The Master and Margarita", "Mikhail Bulgakov", "9780679760801"),
          new Book("Brave New World", "Aldous Huxley", "9780060850524")
      ));
    };
  }
}
