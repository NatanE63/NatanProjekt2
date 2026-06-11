# Requirements

This file is the explicit capability and coverage contract for the project.

## Active

### R001 — Manage library books through REST endpoints for listing, viewing, searching, creating, updating, and deleting books.
- Class: core-capability
- Status: active
- Description: Manage library books through REST endpoints for listing, viewing, searching, creating, updating, and deleting books.
- Why it matters: Book catalog management is a core assignment capability and anchors the rest of the library workflow.
- Source: user
- Primary owning slice: M001/S01
- Supporting slices: M001/S02
- Validation: mapped
- Notes: Must match the TODO API contract under /api/books with expected HTTP status codes.

### R002 — Borrow and return books with availability rules enforced so unavailable books cannot be borrowed twice.
- Class: primary-user-loop
- Status: active
- Description: Borrow and return books with availability rules enforced so unavailable books cannot be borrowed twice.
- Why it matters: The main user loop is lending and returning books correctly.
- Source: user
- Primary owning slice: M001/S02
- Supporting slices: M001/S03
- Validation: mapped
- Notes: Borrow must return 201 on success and 409 when the book is already borrowed.

### R003 — Track overdue loans and expose them through a dedicated REST endpoint.
- Class: core-capability
- Status: active
- Description: Track overdue loans and expose them through a dedicated REST endpoint.
- Why it matters: Overdue reporting is a required domain behavior in the assignment.
- Source: user
- Primary owning slice: M001/S03
- Supporting slices: none
- Validation: mapped
- Notes: Requires the repository query for active loans past due date.

### R004 — Use the assignment-defined package structure and service layering, with controllers depending on service interfaces rather than implementations.
- Class: constraint
- Status: active
- Description: Use the assignment-defined package structure and service layering, with controllers depending on service interfaces rather than implementations.
- Why it matters: The rubric explicitly grades structural correctness and dependency-injection style.
- Source: user
- Primary owning slice: M001/S01
- Supporting slices: M001/S05
- Validation: mapped
- Notes: TODO spec wins over the current repository layout when they conflict.

### R005 — Persist books and loans with JPA entities, correct relationships, and the required custom repository query.
- Class: integration
- Status: active
- Description: Persist books and loans with JPA entities, correct relationships, and the required custom repository query.
- Why it matters: The API behavior depends on correct persistence mapping and query behavior.
- Source: user
- Primary owning slice: M001/S01
- Supporting slices: M001/S03
- Validation: mapped
- Notes: Includes Book to Loan mapping and findByReturnedAtIsNullAndDueDateBefore(LocalDate date).

### R006 — Publish a Spring borrow event and update book borrowCount in a listener when a loan is created.
- Class: integration
- Status: active
- Description: Publish a Spring borrow event and update book borrowCount in a listener when a loan is created.
- Why it matters: The assignment explicitly requires event-driven borrow counting and logging.
- Source: user
- Primary owning slice: M001/S03
- Supporting slices: M001/S02
- Validation: mapped
- Notes: Should follow the BookBorrowedEvent pattern from the TODO.

### R007 — Provide the required bean scopes and custom beans, including a prototype LoanConfig and custom ISBNValidator, with code comments explaining scope choices.
- Class: quality-attribute
- Status: active
- Description: Provide the required bean scopes and custom beans, including a prototype LoanConfig and custom ISBNValidator, with code comments explaining scope choices.
- Why it matters: Bean scope behavior is part of the grading rubric and must be visible in code.
- Source: user
- Primary owning slice: M001/S04
- Supporting slices: M001/S05
- Validation: mapped
- Notes: Prototype behavior should be intentional and explained, not decorative.

### R008 — Return consistent JSON error responses with the required HTTP status codes through a global exception handler.
- Class: failure-visibility
- Status: active
- Description: Return consistent JSON error responses with the required HTTP status codes through a global exception handler.
- Why it matters: The assignment requires visible, centralized error handling without try/catch in controllers.
- Source: user
- Primary owning slice: M001/S02
- Supporting slices: M001/S05
- Validation: mapped
- Notes: Error JSON should include status, message, and timestamp.

### R009 — Seed the in-memory database with five initial books so the API is usable immediately after startup.
- Class: launchability
- Status: active
- Description: Seed the in-memory database with five initial books so the API is usable immediately after startup.
- Why it matters: The backend needs realistic starting data for demonstration and verification.
- Source: user
- Primary owning slice: M001/S01
- Supporting slices: none
- Validation: mapped
- Notes: H2 in-memory is acceptable and already aligns with the repo.

### R010 — Prove loan behavior with at least five unit tests for the loan service implementation covering the required scenarios.
- Class: quality-attribute
- Status: active
- Description: Prove loan behavior with at least five unit tests for the loan service implementation covering the required scenarios.
- Why it matters: The rubric explicitly awards points for these tests and they verify core rules.
- Source: user
- Primary owning slice: M001/S05
- Supporting slices: M001/S02,M001/S03
- Validation: mapped
- Notes: At least the five named scenarios from the TODO should be covered.

### R011 — Provide an API.http file with at least ten calls covering the required REST endpoints and expected behaviors.
- Class: operability
- Status: active
- Description: Provide an API.http file with at least ten calls covering the required REST endpoints and expected behaviors.
- Why it matters: The assignment requires a runnable verification artifact for the API surface.
- Source: user
- Primary owning slice: M001/S05
- Supporting slices: M001/S02,M001/S03
- Validation: mapped
- Notes: Current test-api.http is out of sync and should be replaced or rewritten.

### R012 — Provide a submission-ready README with project description, ASCII entity diagram, startup instructions, and scope justification.
- Class: launchability
- Status: active
- Description: Provide a submission-ready README with project description, ASCII entity diagram, startup instructions, and scope justification.
- Why it matters: Documentation is a required deliverable for the assignment.
- Source: user
- Primary owning slice: M001/S05
- Supporting slices: M001/S01,M001/S04
- Validation: mapped
- Notes: README should describe the final implemented structure, not the current scaffold.

## Validated

## Deferred

### R013 — Stronger validation beyond the assignment minimum may be added later if it does not complicate the required implementation.
- Class: quality-attribute
- Status: deferred
- Description: Stronger validation beyond the assignment minimum may be added later if it does not complicate the required implementation.
- Why it matters: Extra polish can help only after the rubric-critical behavior is complete.
- Source: inferred
- Primary owning slice: none
- Supporting slices: none
- Validation: unmapped
- Notes: Do not let extra validation distort the assignment-focused design.

## Out of Scope

### R014 — No frontend or UI should be built for this project.
- Class: anti-feature
- Status: out-of-scope
- Description: No frontend or UI should be built for this project.
- Why it matters: This prevents scope drift away from the backend-only assignment target.
- Source: user
- Primary owning slice: none
- Supporting slices: none
- Validation: n/a
- Notes: Verification will be via HTTP calls, tests, and documentation only.

### R015 — Do not add production deployment work or external database setup beyond the required in-memory runtime.
- Class: constraint
- Status: out-of-scope
- Description: Do not add production deployment work or external database setup beyond the required in-memory runtime.
- Why it matters: The assignment is about local backend behavior, not production infrastructure.
- Source: inferred
- Primary owning slice: none
- Supporting slices: none
- Validation: n/a
- Notes: Keep infrastructure minimal and aligned with H2 in-memory execution.

## Traceability

| ID | Class | Status | Primary owner | Supporting | Proof |
|---|---|---|---|---|---|
| R001 | core-capability | active | M001/S01 | M001/S02 | mapped |
| R002 | primary-user-loop | active | M001/S02 | M001/S03 | mapped |
| R003 | core-capability | active | M001/S03 | none | mapped |
| R004 | constraint | active | M001/S01 | M001/S05 | mapped |
| R005 | integration | active | M001/S01 | M001/S03 | mapped |
| R006 | integration | active | M001/S03 | M001/S02 | mapped |
| R007 | quality-attribute | active | M001/S04 | M001/S05 | mapped |
| R008 | failure-visibility | active | M001/S02 | M001/S05 | mapped |
| R009 | launchability | active | M001/S01 | none | mapped |
| R010 | quality-attribute | active | M001/S05 | M001/S02,M001/S03 | mapped |
| R011 | operability | active | M001/S05 | M001/S02,M001/S03 | mapped |
| R012 | launchability | active | M001/S05 | M001/S01,M001/S04 | mapped |
| R013 | quality-attribute | deferred | none | none | unmapped |
| R014 | anti-feature | out-of-scope | none | none | n/a |
| R015 | constraint | out-of-scope | none | none | n/a |

## Coverage Summary

- Active requirements: 12
- Mapped to slices: 12
- Validated: 0
- Unmapped active requirements: 0
