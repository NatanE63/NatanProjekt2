# M001: Assignment-complete library backend

**Vision:** Deliver a backend-only Spring Boot e-book library API that matches the `TODO.md` assignment contract closely, reusing the current scaffold where useful but reshaping it whenever the scaffold conflicts with the required package structure, endpoint contract, or grading rubric.

## Success Criteria

- The backend exposes the full assignment REST contract for books and loans under `/api/*`.
- The primary borrow/return workflow behaves correctly against persisted data with the required status codes.
- Overdue reporting and borrow-count side effects work through JPA plus Spring events.
- The project includes the required tests, HTTP verification artifact, seed data, and README for submission.

## Slices

- [ ] **S01: Reshape domain and book API to the TODO contract** `risk:high` `depends:[]`
  > After this: `/api/books` endpoints work against H2 seed data with the required entity structure and package layout in place.

- [ ] **S02: Implement borrow-return workflow and error contract** `risk:high` `depends:[S01]`
  > After this: A user can borrow an available book, gets `409` for a second borrow, and can return the loan through the required `/api/loans` paths.

- [ ] **S03: Add overdue reporting and borrow event handling** `risk:medium` `depends:[S02]`
  > After this: Overdue loans are queryable, and borrowing a book triggers an event that increments `borrowCount` and logs the action.

- [ ] **S04: Add custom beans, prototype scope, and assignment-specific config** `risk:medium` `depends:[S01]`
  > After this: The required `ISBNValidator` and prototype `LoanConfig` exist with comments explaining scope choices and fit into the final package structure.

- [ ] **S05: Finish verification and submission artifacts** `risk:low` `depends:[S02,S03,S04]`
  > After this: The project has passing unit tests, a spec-aligned `API.http`, and a submission-ready `README.md`.

## Boundary Map

### S01 → S02

Produces:
- Stable `/api/books` REST contract with create/read/update/delete/search/available endpoints
- `Book` entity shape, repository, service interface, and service implementation aligned to the assignment
- Seeded H2 startup data and package structure that downstream loan flows can depend on

Consumes:
- nothing (first slice)

### S02 → S03

Produces:
- Stable borrow/return service contract for creating and closing loans
- Exception mapping for `404` and `409` responses with required JSON shape
- Loan persistence rules that guarantee only one active loan per unavailable book

Consumes:
- `Book` persistence and availability state from S01

### S01 → S04

Produces:
- Final package layout and configuration location where custom beans and scope definitions belong
- Domain naming and runtime wiring conventions that config beans can plug into cleanly

Consumes:
- nothing (first slice)

### S02,S03,S04 → S05

Produces:
- Verified backend behavior with testable contracts and live endpoints ready for documentation and HTTP verification artifacts

Consumes:
- Book API from S01
- Borrow/return and exception behavior from S02
- Overdue/event behavior from S03
- Bean scope and config behavior from S04
