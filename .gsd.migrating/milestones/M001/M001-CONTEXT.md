# M001: Assignment-complete library backend

**Gathered:** 2026-05-21
**Status:** Ready for planning

## Project Description

Build a backend-only Spring Boot e-book library API that matches the assignment contract in `TODO.md`. The repository already contains a partial backend, but the current package layout, endpoint paths, and some supporting artifacts are off-spec and need to be reshaped to the required library-oriented structure and API contract.

## Why This Milestone

This milestone turns the existing partial scaffold into a submission-ready backend that matches the assignment rubric closely enough to be graded on behavior, structure, and deliverables rather than on intent. It matters now because the current code is close enough to reuse, but far enough from the TODO contract that leaving it as-is risks losing points across routing, layering, eventing, scopes, tests, and verification artifacts.

## User-Visible Outcome

### When this milestone is complete, the user can:

- manage books through the required `/api/books` endpoints, including listing, viewing, searching, creating, updating, and deleting books
- borrow and return books through the required `/api/loans` endpoints and inspect overdue loans with correct HTTP responses

### Entry point / environment

- Entry point: Spring Boot REST API on `http://localhost:8080`
- Environment: local dev
- Live dependencies involved: H2 in-memory database

## Completion Class

- Contract complete means: the required endpoints, package structure, entities, service interfaces, custom query, events, scopes, exception JSON, tests, `API.http`, and `README.md` all exist and match the assignment contract
- Integration complete means: book persistence, loan persistence, business rules, exception handling, and event-driven borrow count updates work together through the live API
- Operational complete means: the app starts cleanly with H2 in-memory data, exposes the required endpoints, and is immediately usable with seeded books

## Final Integrated Acceptance

To call this milestone complete, we must prove:

- a user can create or inspect books, borrow an available book, fail to borrow it again with `409`, return it, and observe the expected API responses
- overdue loans can be queried through the required endpoint using persisted due dates and active-loan filtering
- the final verification is not just code inspection: the build, tests, and HTTP verification artifact must all align with the implemented API

## Architectural Decisions

### Assignment contract over scaffold

**Decision:** When the current repository conflicts with `TODO.md`, the assignment contract wins.

**Rationale:** The project is being judged against the assignment rubric, and the current scaffold already shows signs of earlier-exercise API shapes that would cost points if preserved.

**Alternatives Considered:**
- Preserve the current API and structure where practical — rejected because it risks drifting away from the rubric in exactly the areas that are graded

### Backend-only scope

**Decision:** Keep the milestone strictly backend-only and verify through tests and HTTP calls rather than adding any UI.

**Rationale:** The user explicitly scoped the work to backend only, and the assignment deliverables are API, tests, data, and documentation.

**Alternatives Considered:**
- Add a minimal UI for demonstration — rejected because it adds scope without improving rubric coverage

### Thin controllers with interface-driven services

**Decision:** Controllers remain REST-only and depend on service interfaces, with business rules isolated in service implementations.

**Rationale:** This matches the TODO requirements and keeps the reshaped code easy to test and reason about.

**Alternatives Considered:**
- Put more behavior in controllers to move faster — rejected because it violates the assignment rules and weakens testability

## Error Handling Strategy

Use `@RestControllerAdvice` for centralized error mapping and keep controllers free of `try/catch`. Missing books or loans return `404`, borrowing an unavailable book returns `409`, and error JSON includes `status`, `message`, and `timestamp`. Empty result-style queries such as overdue loans return `200` with a list rather than erroring. No distributed-system retry logic is needed because the runtime is a local Spring Boot app with H2 and in-process business rules.

## Risks and Unknowns

- Current code shape differs from the TODO contract — reshaping routes, packages, and supporting classes may touch many files
- Existing `test-api.http` is off-spec — it could mislead verification unless replaced with a contract-accurate artifact
- Some current scope/debug classes may reflect earlier exercises rather than the required final design — keeping the wrong pieces could create rubric drift

## Existing Codebase / Prior Art

- `src/main/java/edu/technischools/java/springboot/exam/controller/BookController.java` — existing REST controller, but currently uses `/books` and off-spec update semantics
- `src/main/java/edu/technischools/java/springboot/exam/controller/LoanController.java` — existing loan controller, but currently uses borrow/return/cart paths that do not match the required `/api/loans` contract
- `src/main/resources/application.yml` — already aligned to H2 in-memory startup, which fits the assignment well
- `test-api.http` — existing HTTP verification file, but currently mismatched to the TODO API and should be rewritten

## Relevant Requirements

- R001 — establish the required book-management API
- R002 — establish correct borrow/return flow and availability rules
- R003 — add overdue-loan behavior
- R004 — enforce the assignment package structure and layering
- R005 — implement the required JPA relations and custom query
- R006 — add borrow events and borrow-count updates
- R007 — implement required bean scopes and custom beans
- R008 — centralize JSON error handling
- R009 — seed the in-memory database
- R010 — prove behavior with unit tests
- R011 — provide API verification calls
- R012 — provide submission-ready documentation

## Scope

### In Scope

- Reshape the existing backend to the assignment-defined library structure
- Implement the required `/api/books` and `/api/loans` endpoints and status codes
- Add or fix JPA relations, repository query methods, services, events, config beans, exception handling, tests, seed data, `API.http`, and `README.md`

### Out of Scope / Non-Goals

- Any frontend or UI
- Production deployment work or external database setup
- Extra validation or architecture that goes beyond the assignment unless it is small and does not distort the spec-driven design

## Technical Constraints

- Use Spring Boot 3.5.6 with Java 17 and Maven as already configured
- Keep H2 in-memory as the runtime database
- Follow the TODO rule that controllers inject interfaces, not implementations
- Avoid a separate `dto` package if the assignment says request/response shapes should stay with model classes

## Integration Points

- Spring Data JPA — persists `Book` and `Loan` and supports the required overdue query
- Spring application events — publish a borrow event and handle `borrowCount` updates plus logging
- H2 database — stores seeded books and live loan data during local verification

## Testing Requirements

The milestone should be proven with a mix of unit and behavioral checks. At minimum, implement the five named `LoanServiceImpl` unit tests from the TODO and ensure they cover borrow success, double-borrow rejection, return behavior, overdue detection, and borrow-count changes. Use build/test commands for command-level verification and a rewritten `API.http` for behavioral verification of the live REST API.

## Acceptance Criteria

- `/api/books` endpoints exist and match the TODO contract, including search and available filters
- `/api/loans` endpoints exist and match the TODO contract, including overdue and return behavior
- JPA mapping between `Book` and `Loan` is correct and supports active overdue lookup
- Borrowing an unavailable book returns `409` and does not create a second active loan
- Borrowing publishes the required event and increments `borrowCount` through a listener
- Required custom beans and prototype scope exist with code comments explaining why that scope is used
- Seed data provides five books on startup
- Unit tests, `API.http`, and `README.md` all match the final implemented API rather than the old scaffold

## Open Questions

- Whether the current package root should be renamed literally to the TODO example or just reshaped to the same structure under the existing project namespace — current direction is to follow the TODO intent closely during implementation
- Whether any existing scope/debug helper classes are reusable or should be removed during the reshape