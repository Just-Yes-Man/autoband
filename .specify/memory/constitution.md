<!--
Sync Impact Report
- Version change: template-version-placeholder -> 1.0.0
- Modified principles:
	- template-principle-1 -> I. Java 21 + Spring Boot Baseline
	- template-principle-2 -> II. Basic Authentication Is Mandatory
	- template-principle-3 -> III. PostgreSQL Persistence with Dockerized Runtime
	- template-principle-4 -> IV. API Contract Visibility via OpenAPI/Swagger
	- template-principle-5 -> V. Test and Quality Gates Are Non-Negotiable
- Added sections:
	- Technical Standards & Constraints
	- Delivery Workflow & Definition of Done
- Removed sections:
	- None
- Templates requiring updates:
	- updated: .specify/templates/plan-template.md
	- updated: .specify/templates/spec-template.md
	- updated: .specify/templates/tasks-template.md
	- checked-no-change: .github/prompts/speckit.analyze.prompt.md
	- checked-no-change: .github/prompts/speckit.checklist.prompt.md
	- checked-no-change: .github/prompts/speckit.clarify.prompt.md
	- checked-no-change: .github/prompts/speckit.constitution.prompt.md
	- checked-no-change: .github/prompts/speckit.implement.prompt.md
	- checked-no-change: .github/prompts/speckit.plan.prompt.md
	- checked-no-change: .github/prompts/speckit.specify.prompt.md
	- checked-no-change: .github/prompts/speckit.tasks.prompt.md
	- checked-no-change: .github/prompts/speckit.taskstoissues.prompt.md
	- updated: HELP.md
- Follow-up TODOs:
	- None
-->

# Autoband Constitution

## Core Principles

### I. Java 21 + Spring Boot Baseline
All backend services MUST be implemented using Java 21 and Spring Boot. New modules,
examples, and automation scripts MUST target Java 21 compatibility and Maven-based
builds. Introducing alternative backend runtimes requires a constitution amendment.

Rationale: A single runtime baseline minimizes integration drift and build instability.

### II. Basic Authentication Is Mandatory
Every externally reachable HTTP endpoint (except explicit health/readiness and API
documentation endpoints) MUST require HTTP Basic Authentication configured through
Spring Security. Credentials MUST NOT be hardcoded and MUST be supplied via
environment variables or secret management.

Rationale: Basic Auth provides a minimal and enforceable security floor suitable for
current project scope while keeping operational complexity controlled.

### III. PostgreSQL Persistence with Dockerized Runtime
Persistent data MUST be stored in PostgreSQL. Local development and CI integration
MUST run PostgreSQL through Docker or Docker Compose with reproducible container
configuration committed in the repository. Schema changes MUST be versioned and
applied through migrations.

Rationale: PostgreSQL consistency and containerized parity reduce environment-specific
defects and deployment surprises.

### IV. API Contract Visibility via OpenAPI/Swagger
REST APIs MUST be documented with an OpenAPI specification exposed through Swagger
UI in non-production environments. Any endpoint or payload change MUST update the
OpenAPI contract in the same change set.

Rationale: Living API documentation improves integration speed and prevents contract
misalignment across consumers.

### V. Test and Quality Gates Are Non-Negotiable
Each feature MUST include unit tests and integration tests for security and database
paths when those paths are affected. Pull requests MUST fail if tests fail, security
configuration is bypassed, or API contract updates are missing for behavior changes.

Rationale: Enforced quality gates keep regressions detectable and preserve service
trustworthiness over time.

## Technical Standards & Constraints

- Backend stack MUST use Spring Boot with Java 21 and Maven.
- Database connectivity MUST target PostgreSQL using environment-driven
	configuration.
- Docker assets (`Dockerfile`, `docker-compose.yml`, or equivalent) MUST be kept
	operational for local development.
- API docs MUST expose OpenAPI/Swagger for developer environments and MAY be
	restricted in production.
- Configuration values for credentials, URLs, and ports MUST be externalized.

## Delivery Workflow & Definition of Done

For each backend feature, planning artifacts MUST specify security impact,
database impact, API contract impact, and test strategy. A change is Done only if:

- Code compiles with Java 21 and `mvn test` passes.
- Basic Auth rules are applied to protected endpoints.
- PostgreSQL-backed behavior is validated in tests.
- Dockerized local execution instructions remain valid.
- OpenAPI/Swagger documentation is updated for any API change.

## Governance

This constitution overrides conflicting project conventions. Amendments require a
documented proposal, review approval from project maintainers, and a migration plan
for in-flight work when principles change.

Versioning policy for this constitution follows semantic versioning:

- MAJOR: Removing or redefining a principle in a backward-incompatible way.
- MINOR: Adding a new principle or materially expanding governance obligations.
- PATCH: Clarifications and wording improvements without changing obligations.

Compliance review is REQUIRED during planning (`spec`/`plan`), task generation,
and pull request review. Reviewers MUST explicitly confirm constitution alignment.

**Version**: 1.0.0 | **Ratified**: 2026-03-06 | **Last Amended**: 2026-03-06
