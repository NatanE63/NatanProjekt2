# Decisions Register

<!-- Append-only. Never edit or remove existing rows.
     To reverse a decision, add a new row that supersedes it.
     Read this file at the start of any planning or research phase. -->

| # | When | Scope | Decision | Choice | Rationale | Revisable? | Made By |
|---|------|-------|----------|--------|-----------|------------|---------|
| D001 | M001 planning | architecture | Source of truth for implementation shape | When the current repository conflicts with `TODO.md`, follow the assignment contract. | The project is graded against the assignment rubric, and the current scaffold already differs from the required API and package shape. | No | human |
| D002 | M001 planning | scope | Delivery surface for the milestone | Keep the project backend-only and verify through tests plus HTTP calls rather than adding a UI. | The user explicitly scoped the work to backend only, and the required deliverables are API, tests, data, and documentation. | Yes | human |
| D003 | M001 planning | pattern | Application layering pattern | Use thin REST controllers that depend on service interfaces, with business rules in service implementations. | This matches the TODO requirements and keeps the reshaped code testable and assignment-compliant. | No | collaborative |
