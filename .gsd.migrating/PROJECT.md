# Project

## What This Is
A backend-only Spring Boot e-book library API for a course assignment. The current repository already contains a partial Spring Boot/H2 scaffold, but its package layout and endpoint contracts do not fully match the assignment in `TODO.md`. The project state is therefore: partially built, structurally close, but still needing reshaping to the required contract.

## Core Value
The one thing that must work even if everything else is cut is the assignment-grade backend flow: manage books and complete borrow/return operations correctly through the required REST API with the expected status codes and business rules.

## Project Shape

- **Complexity:** complex
- **Why:** The work is still a single milestone, but it spans REST contract reshaping, JPA relations, service layering, Spring events, bean scopes, exception handling, tests, and submission artifacts that all need to align to a strict rubric.

## Current State
A Spring Boot 3.5.6 / Java 17 Maven project exists with H2 configured in-memory. The repo already contains controllers, entities, repositories, services, exception classes, and some scope-related code, but the current API shape reflects an earlier exercise rather than the final assignment contract. `test-api.http` is also out of sync with the required `/api/books` and `/api/loans` surface.

## Architecture / Key Patterns
The project will follow the assignment-defined library package structure and keep controllers thin. Controllers depend on service interfaces, business rules live in service implementations, persistence uses Spring Data JPA, errors flow through `@RestControllerAdvice`, borrow side effects are handled through Spring events/listeners, and required custom beans/scopes live in configuration.

## Capability Contract
See `.gsd/REQUIREMENTS.md` for the explicit capability contract, requirement status, and coverage mapping.

## Milestone Sequence

- [ ] M001: Assignment-complete library backend — Deliver the full backend-only library API, aligned to `TODO.md`, with tests and submission artifacts.