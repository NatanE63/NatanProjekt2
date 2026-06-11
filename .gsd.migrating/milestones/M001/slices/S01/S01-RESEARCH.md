# M001 S01 Research — Reshape domain and book API to the TODO contract

**Date:** 2026-05-21

## Summary

The current codebase is only partially aligned with the assignment contract. The TODO requires a `com.example.library`-style package layout, `/api/books` and `/api/loans` routes, entity/repository shapes for `Book` and `Loan`, seeded H2 startup data, and a book API that stays consistent with the assignment’s model-layer placement. In contrast, the existing scaffold uses `edu.technischools.java.springboot.exam`, off-spec paths like `/books` and `/loans/borrow`, and legacy scope/debug classes that belong to earlier exercises rather than the final rubric.

For this slice, the main job is to establish the stable domain and book API foundation that downstream loan/event/config work can build on. The highest-risk gaps are structural: the package tree currently appears to contain only service and scope classes, with no discovered controllers, repositories, models, or exception layer in `src/main/java`. That means S01 should likely be treated as a reshape, not a tweak: create/relocate the contract-aligned domain layer, book repository/service/controller, seed data, and error scaffolding so S02 can implement loans against a stable book availability model.

## Recommendation

Follow the TODO contract over the existing scaffold and normalize the codebase around a clean library domain: `Book` + `Loan` entities under the model package, Spring Data repositories with the required derived/custom methods, thin REST controllers under `/api/books`, and centralized not-found/error handling ready for both books and loans. Keep the book API contract-driven first, because loan borrowing/return logic depends on authoritative book availability and the existence of seeded records.

Do not preserve the off-spec `/books` and `/loans/*` route shapes or the earlier session/cart/debug classes in the public API. The research strongly suggests the repo already contains enough scaffolding to reuse concepts, but the assignment rubric is judging final structure and endpoint names, so S01 should reshape the surface area now to avoid compounding mismatch into later slices.

## Implementation Landscape

### Key Files

- `TODO.md` — authoritative contract for package structure, endpoint paths, JPA relationships, seed data, and error shape.
- `src/main/java/edu/technischools/java/springboot/exam/service/BookService.java` — currently a simple CRUD-oriented service with `getById`, availability updates, and author filtering; needs to be moved/adapted into the contract package layout and ultimately wired through interface-driven controller usage.
- `src/main/java/edu/technischools/java/springboot/exam/service/LoanService.java` — legacy loan workflow showing old session/cart behavior; not spec-aligned for `/api/loans` and should be treated as a pattern source only.
- `src/main/java/edu/technischools/java/springboot/exam/scope/LoanCart.java` and `AuditLogger.java` — earlier exercise scope demos; useful only as proof that scope annotations already exist in the repo, but they are not part of the TODO API surface.
- `src/main/resources/application.yml` — H2 + JPA bootstrap is already in place and can be kept while reshaping the domain.
- `test-api.http` — currently points to non-`/api` paths and will need replacement later, but it is not the first blocker for this slice.

### Build Order

1. Establish the final domain/package layout and move the core entities/repositories into the assignment structure.
2. Implement/reshape the book repository + service + REST controller around `/api/books` and the required search/available endpoints.
3. Add seed data for five books so the API is immediately verifiable.
4. Add or adapt exception types/handler so missing books already return contract-shaped JSON, since downstream slices will reuse this behavior.

Book API stability is the unblocker for later loan work because borrowing, returning, and overdue queries all depend on consistent book identity and availability state.

### Verification Approach

- Run the project’s build/tests once the package reshape is in place to ensure the app still starts with H2 and the new package wiring.
- Verify the live API later through `API.http` / HTTP calls against:
  - `GET /api/books`
  - `GET /api/books/{id}`
  - `GET /api/books/available`
  - `GET /api/books/search?author=...`
  - `POST/PUT/DELETE /api/books/...`
- Confirm startup seed data returns five books without manual database setup.

## Constraints

- The TODO explicitly requires controllers to depend on service interfaces, not implementations.
- The assignment wants model classes to carry request/response shapes instead of a separate DTO package.
- H2 is in-memory, so seed data must be provided at startup via a runner or `data.sql`.
- The repository currently contains legacy endpoints and scope examples that should not be carried forward into the final public API.

## Common Pitfalls

- **Keeping legacy routes** — the existing `/books` and `/loans/borrow` paths will drift from the rubric; use `/api/*` now.
- **Leaving structure partially reshaped** — if the package tree remains split between old scaffold names and new contract names, later slices will inherit inconsistency and increase test/verification churn.

## Skills Discovered

| Technology | Skill | Status |
|------------|-------|--------|
| API design / HTTP contract alignment | `api-design` | available |
| Observable backend behavior | `observability` | available |
| Code review / change validation | `review`, `verify-before-complete` | available |

## Sources

- Assignment contract and package/endpoint requirements (source: `TODO.md`)
- Existing scaffold behavior and service patterns (source: `src/main/java/edu/technischools/java/springboot/exam/service/BookService.java`, `src/main/java/edu/technischools/java/springboot/exam/service/LoanService.java`, `src/main/resources/application.yml`, `test-api.http`)