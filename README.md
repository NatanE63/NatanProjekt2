# Biblioteka e-booków — Spring Boot REST API

## Opis projektu

Aplikacja do zarządzania wypożyczalnią cyfrowych książek zrealizowana jako REST API w Spring Boot 3.5.6.  
Użytkownicy mogą przeglądać katalog, wypożyczać i zwracać książki.  
Projekt demonstruje kluczowe funkcje frameworka Spring: JPA, Dependency Injection, Eventy, Scopy beanów oraz obsługę wyjątków.

**Technologie:** Java 17, Spring Boot 3.5.6, Spring Data JPA, H2 (file-based), Maven

---

## Diagram encji (ASCII)

```
+------------------+          +---------------------+
|      BOOK        |          |        LOAN         |
+------------------+          +---------------------+
| id (PK)          |<---+     | id (PK)             |
| title            |    |     | borrowedBy          |
| author           |    +-----| book_id (FK)        |
| isbn (unique)    |          | borrowedAt          |
| available        |          | dueDate             |
| borrowCount      |          | returnedAt          |
+------------------+          |  (null = aktywne)   |
                              +---------------------+

Relacja: Book 1 ────< * Loan  (@OneToMany / @ManyToOne)
```

---

## Endpointy REST

### Książki (`/api/books`)

| Metoda | Ścieżka                   | Opis                     | Kod     |
|--------|---------------------------|--------------------------|---------|
| GET    | /api/books                | Lista wszystkich książek | 200     |
| GET    | /api/books/{id}           | Szczegóły książki        | 200/404 |
| GET    | /api/books/available      | Tylko dostępne           | 200     |
| GET    | /api/books/search?author= | Szukaj po autorze        | 200     |
| POST   | /api/books                | Dodaj książkę            | 201     |
| PUT    | /api/books/{id}           | Edytuj książkę           | 200/404 |
| DELETE | /api/books/{id}           | Usuń książkę             | 204/404 |

### Wypożyczenia (`/api/loans`)

| Metoda | Ścieżka                | Opis                           | Kod     |
|--------|------------------------|--------------------------------|---------|
| GET    | /api/loans             | Lista wszystkich wypożyczeń    | 200     |
| GET    | /api/loans/{id}        | Szczegóły wypożyczenia         | 200/404 |
| GET    | /api/loans/active      | Aktywne (nie zwrócone)         | 200     |
| GET    | /api/loans/overdue     | Przeterminowane                | 200     |
| GET    | /api/loans/cart        | Koszyk bieżącej sesji          | 200     |
| POST   | /api/loans             | Wypożycz książkę               | 201/409 |
| PUT    | /api/loans/{id}/return | Zwróć książkę                  | 200/404 |

#### Przykładowe ciało żądania POST /api/loans

```json
{
  "bookId": 1,
  "borrowedBy": "Jan Kowalski",
  "daysToReturn": 14
}
```

---

## Instrukcja uruchomienia

**Wymagania:** Java 17+, Maven 3.8+

```bash
cd projekt2
mvn spring-boot:run
```

Aplikacja startuje na `http://localhost:8080`.

**H2 Console** (podgląd bazy w przeglądarce):
```
URL:      http://localhost:8080/h2-console
JDBC URL: jdbc:h2:file:./data/librarydb
User:     sa
Password: (puste)
```

**Testy jednostkowe:**
```bash
mvn test
```

Przy starcie aplikacja automatycznie ładuje 5 przykładowych książek:
Solaris (Lem), Dune (Herbert), 1984 (Orwell), Mistrz i Małgorzata (Bułhakow), Nowy Wspaniały Świat (Huxley).

---

## Scopy beanów i uzasadnienie

| Bean              | Scope         | Uzasadnienie                                                                                         |
|-------------------|---------------|------------------------------------------------------------------------------------------------------|
| `BookServiceImpl` | **Singleton** | Bezstanowy serwis — jedna instancja wystarczy dla wszystkich żądań, bezpieczna wielowątkowo.         |
| `LoanServiceImpl` | **Singleton** | Bezstanowy serwis — brak pól zmienianych między żądaniami.                                           |
| `LoanConfig`      | **Prototype** | Konfiguracja wypożyczenia (maxDays, penaltyPerDay) tworzona per użycie — izoluje stan między wywołaniami. |
| `AuditLogger`     | **Prototype** | Każdy komponent potrzebuje własnej, niezależnej listy wpisów logów.                                  |
| `LoanCart`        | **Session**   | Koszyk jest specyficzny dla sesji użytkownika — każdy klient ma swój własny, izolowany koszyk.       |

---

## Eventy Spring

Przy każdym wypożyczeniu (`POST /api/loans`) `LoanServiceImpl` publikuje `BookBorrowedEvent`.  
`BookBorrowedEventListener` odbiera event i:

1. Inkrementuje pole `borrowCount` w encji `Book`
2. Zapisuje zaktualizowaną książkę w bazie
3. Loguje informację: tytuł, czytelnik, łączna liczba wypożyczeń

Zastosowanie eventów rozsprzęga logikę serwisu od efektów ubocznych — serwis nie musi znać listenera.

---

## Obsługa wyjątków

Globalny handler `@RestControllerAdvice` przechwytuje wyjątki i zwraca spójny JSON:

```json
{
  "status": 404,
  "message": "Nie znaleziono książki o id: 99",
  "timestamp": "2026-06-11T10:00:00"
}
```

| Wyjątek                    | Kod HTTP |
|----------------------------|----------|
| `BookNotFoundException`    | 404      |
| `BookNotAvailableException`| 409      |
| `Exception`                | 500      |

Kontrolery nie zawierają żadnych bloków `try/catch`.
