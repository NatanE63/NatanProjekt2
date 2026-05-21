# Projekt 2 – Biblioteka e-booków

## Opis projektu
Aplikacja do zarządzania wypożyczalnią cyfrowych książek.
Użytkownicy mogą przeglądać katalog, wypożyczać i zwracać książki.
Projekt realizowany w zespole 2–3 osobowym w ciągu 2 tygodni.

---

## Encje

### Book
| Pole        | Typ     | Opis                          |
|-------------|---------|-------------------------------|
| id          | Long    | klucz główny, auto            |
| title       | String  | tytuł książki                 |
| author      | String  | autor                         |
| isbn        | String  | numer ISBN (unikalny)         |
| available   | boolean | czy dostępna do wypożyczenia  |
| borrowCount | int     | liczba wypożyczeń (łącznie)   |

### Loan
| Pole        | Typ           | Opis                          |
|-------------|---------------|-------------------------------|
| id          | Long          | klucz główny, auto            |
| book        | Book (FK)     | wypożyczona książka (@ManyToOne) |
| borrowedBy  | String        | imię i nazwisko czytelnika    |
| borrowedAt  | LocalDate     | data wypożyczenia             |
| dueDate     | LocalDate     | termin zwrotu                 |
| returnedAt  | LocalDate     | data zwrotu (null = nie zwrócona) |

---

## Wymagane endpointy REST

### Książki (/api/books)
| Metoda | Ścieżka               | Opis                                      | Kod     |
|--------|-----------------------|-------------------------------------------|---------|
| GET    | /api/books            | lista wszystkich książek                  | 200     |
| GET    | /api/books/{id}       | szczegóły książki                         | 200/404 |
| GET    | /api/books/available  | tylko dostępne                            | 200     |
| GET    | /api/books/search     | szukaj po autorze (?author=...)           | 200     |
| POST   | /api/books            | dodaj książkę                             | 201     |
| PUT    | /api/books/{id}       | edytuj dane książki                       | 200/404 |
| DELETE | /api/books/{id}       | usuń książkę                              | 204/404 |

### Wypożyczenia (/api/loans)
| Metoda | Ścieżka                   | Opis                          | Kod     |
|--------|---------------------------|-------------------------------|---------|
| GET    | /api/loans                | lista wypożyczeń              | 200     |
| GET    | /api/loans/{id}           | szczegóły wypożyczenia        | 200/404 |
| GET    | /api/loans/overdue        | przeterminowane wypożyczenia  | 200     |
| POST   | /api/loans                | wypożycz książkę              | 201/409 |
| PUT    | /api/loans/{id}/return    | zwróć książkę                 | 200/404 |

---

## Wymagania techniczne

### Struktura pakietów
```
com.example.library
├── controller     ← tylko REST, zero logiki biznesowej
├── service        ← interfejs + implementacja dla każdego serwisu
├── repository     ← interfejsy Spring Data JPA
├── model          ← encje JPA + klasy żądań/odpowiedzi (bez osobnego dto)
├── event          ← klasy eventów i listenery
├── exception      ← własne wyjątki + GlobalExceptionHandler
└── config         ← klasy @Configuration z @Bean
```

### Interfejsy serwisów (obowiązkowe)
```java
public interface LoanService {
    Loan borrowBook(Long bookId, String borrowedBy, int daysToReturn);
    Loan returnBook(Long loanId);
    List<Loan> findOverdue();
}
```
Controller wstrzykuje interfejs, nie implementację.

### JPA
- Relacja Book -> Loan: @OneToMany(mappedBy = "book")
- Własna metoda w repozytorium:
  List<Loan> findByReturnedAtIsNullAndDueDateBefore(LocalDate date);

### Eventy Spring
Przy wypożyczeniu książki opublikuj event:
```java
public class BookBorrowedEvent extends ApplicationEvent {
    private final Loan loan;
}
```
Listener (@EventListener) zwiększa pole borrowCount w Book i loguje info.

### Scopy beanów
- singleton – serwisy (domyślne)
- prototype – LoanConfig (konfiguracja wypożyczenia: maxDays, penalty) tworzona per użycie

Komentarz w kodzie wyjaśniający wybór scope.

### Własna konfiguracja @Bean
```java
@Bean
public ISBNValidator isbnValidator() { /* własna logika walidacji */ }

@Bean
@Scope("prototype")
public LoanConfig loanConfig() { /* maxDays=14, penaltyPerDay=0.5 */ }
```

### Obsługa wyjątków
@RestControllerAdvice z obsługą:
- ResourceNotFoundException (404) – brak książki lub wypożyczenia
- BookNotAvailableException (409) – książka już wypożyczona
- Odpowiedź JSON: { "status": 409, "message": "...", "timestamp": "..." }

Brak try/catch w kontrolerach.

### Testy jednostkowe
Min. 5 testów dla LoanServiceImpl:
- should_returnLoan_when_bookIsAvailable
- should_throwException_when_bookAlreadyBorrowed
- should_markBookAsAvailable_when_returned
- should_returnOverdueLoans_when_dueDatePassed
- should_incrementBorrowCount_when_borrowed

### Plik API.http
Plik API.http z min. 10 wywołaniami pokrywającymi wszystkie endpointy.

---

## Baza danych
- H2/Sqlite in-memory
- Dane inicjalne: 5 książek przez CommandLineRunner lub data.sql

---

## README.md (wymagany)
1. Opis projektu
2. Diagram encji (ASCII)
3. Instrukcja uruchomienia
4. Opis scopów i uzasadnienie

---

## Punktacja
| Element                              | Punkty |
|--------------------------------------|--------|
| Struktura projektu i pakiety         | 10     |
| JPA – encje, relacje, zapytania      | 15     |
| REST API + kody odpowiedzi           | 20     |
| Interfejsy serwisów + DI             | 10     |
| Eventy Spring                        | 10     |
| Scopy beanów                         | 10     |
| Obsługa wyjątków (@ControllerAdvice) | 10     |
| Testy jednostkowe (min. 5)           | 15     |
| Suma                                 | 100    |

### Przelicznik na ocenę
| Punkty | Ocena           |
|--------|-----------------|
| 90–100 | 6 celujący      |
| 80–89  | 5 bardzo dobry  |
| 65–79  | 4 dobry         |
| 50–64  | 3 dostateczny   |
| 30–49  | 2 dopuszczający |
| 0–29   | 1 niedostateczny|

### Typowe błędy odejmujące punkty
- Logika biznesowa w kontrolerze: -5 pkt
- Brak pliku API.http: -5 pkt
- Controller wstrzykuje implementację zamiast interfejsu: -3 pkt
- Brak komentarza przy niestandardowym scopie: -2 pkt
