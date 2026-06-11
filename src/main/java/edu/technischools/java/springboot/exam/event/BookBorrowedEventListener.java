package edu.technischools.java.springboot.exam.event;

import edu.technischools.java.springboot.exam.model.Book;
import edu.technischools.java.springboot.exam.repository.BookRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
public class BookBorrowedEventListener {

  private static final Logger log = LoggerFactory.getLogger(BookBorrowedEventListener.class);

  private final BookRepository bookRepository;

  public BookBorrowedEventListener(BookRepository bookRepository) {
    this.bookRepository = bookRepository;
  }

  @EventListener
  public void onBookBorrowed(BookBorrowedEvent event) {
    Book book = event.getLoan().getBook();
    book.setBorrowCount(book.getBorrowCount() + 1);
    bookRepository.save(book);
    log.info("Book borrowed: '{}' by {} (total borrows: {})",
        book.getTitle(), event.getLoan().getBorrowedBy(), book.getBorrowCount());
  }
}
