# Project Structure

## 1. Purpose
Define repository and module structure, dependency boundaries, coding conventions, and architectural layering for maintainable enterprise-scale delivery.

## 2. Repository Strategy
Recommended model: monorepo with domain-oriented modular boundaries.

Justification:
- Strong contract alignment across tightly coupled platform domains
- Easier atomic changes for shared event schemas and API contracts
- Unified CI, security scanning, and dependency governance
- Better developer onboarding and cross-team discoverability

Polyrepo considerations were rejected for Version 1 due to coordination overhead and contract drift risk.

## 3. Top-Level Structure
- docs
- platform
- services
- sdk
- connectors
- web
- infra
- scripts
- tests

Suggested directory layout:

- docs
  - architecture and product documentation
- platform
  - shared domain contracts, policy libraries, telemetry packages
- services
  - workflow-service
  - registry-service
  - execution-orchestrator
  - task-dispatcher
  - approval-service
  - scheduler-service
  - policy-service
  - audit-service
  - analytics-service
  - connector-router
  - memory-service
  - admin-service
- sdk
  - agent-sdk
  - tool-sdk
  - policy-sdk
- connectors
  - jira
  - slack
  - github
  - rest
  - sql
  - splunk
  - azure-search
  - kafka
  - redis
  - email
  - mcp
- web
  - console frontend and backend-for-frontend modules
- infra
  - kubernetes manifests or templates
  - observability configuration
  - policy and security baselines
- tests
  - contract tests
  - integration tests
  - e2e platform tests

Foundation implementation currently present:
- applications
  - orchestration-server
- platform
  - core-domain
  - workflow-definition-service
  - workflow-execution-engine
  - distributed-execution
  - agent-runtime
  - tool-runtime
  - knowledge-memory-runtime
  - prompt-runtime
  - registry-platform
  - common
  - config
  - telemetry
  - errors
  - domain-base
  - shared-interfaces
  - events
  - security-abstractions
  - persistence
  - api-foundation
  - api-platform
  - testing-kit
- web
  - ai-studio

Executable composition entrypoint:
- `applications/orchestration-server`
  - Spring Boot main class and runtime bean wiring for API controllers and service contracts
  - local/dev/test/prod profile configuration
  - CORS and OpenAPI configuration
  - seeded demo data and end-to-end workflow execution path

## 4. Layering and Dependency Boundaries
Per service layering:
- domain layer
- application layer
- interface adapters
- infrastructure adapters

Dependency rules:
- domain layer cannot depend on infrastructure layer
- cross-service communication only through API and event contracts
- shared libraries allowed only for cross-cutting concerns and contract models

## 5. Module Ownership Model
- Each service has explicit owning team
- Shared platform modules have dedicated stewardship
- Connector modules owned by integration domain teams with platform security review

## 6. Coding Conventions
- Consistent style and linting standards across all modules
- Mandatory static analysis and security scanning
- Structured logging standards enforced by shared package
- Contract-first API and event schema definitions
- Semantic versioning for reusable modules and SDKs

## 7. Architectural Principles in Repository Design
- SOLID:
  - small focused modules and interface boundaries
- Clean Architecture:
  - business rules isolated from frameworks and adapters
- Hexagonal Architecture:
  - inbound and outbound ports define service contracts
- Dependency Inversion:
  - domain logic depends on abstractions, not concrete infrastructure
- High cohesion and low coupling:
  - domain modules grouped by business capability

## 8. CI and Quality Gates
Mandatory pipeline gates:
- unit and integration tests
- API and event schema compatibility checks
- policy rule tests
- security scanning and dependency vulnerability checks
- architecture boundary checks

## 9. Branch and Release Strategy
- trunk-based development with short-lived branches
- release trains for coordinated service deployments
- canary and rollback automation for runtime services

## 10. Future Repository Evolution
- If connector ecosystem grows rapidly, external connector packs may move to managed companion repositories while preserving contract compliance validation in main CI.

## 11. Local Development and Debugging Experience
Local development requirements:
- One-command local bootstrap for core dependencies (database, cache, event bus)
- Service profile presets for control-plane-only, execution-plane-only, and full-stack runs
- Seed datasets and sample workflows for deterministic local testing

Debugging requirements:
- Correlation id propagation visible in local logs and traces
- Replay fixtures available for failed workflow scenarios
- Contract test suite runnable without external enterprise dependencies

## 12. Contract Governance in CI
- API and event contracts are stored as versioned artifacts in a dedicated contracts module
- Consumer-driven contract checks are mandatory before merge
- Breaking contract changes require explicit architecture review approval
