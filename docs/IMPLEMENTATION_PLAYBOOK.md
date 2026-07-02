# Implementation Playbook

## Document Status
Approved engineering execution guide (pre-implementation)

## Purpose
This playbook defines exactly how the platform will be implemented, in what order, with what quality gates, and under what architectural constraints.

This playbook is binding for all implementation prompts and contributors.

If implementation requires architectural deviation:
1. Update architecture documentation first.
2. Record decision in architecture decisions.
3. Implement only after docs are approved.

---

## 1. Implementation Philosophy
Implementation will follow these principles:
- Foundations first: implement contracts, shared primitives, and cross-cutting infrastructure before feature code.
- Interface-first: define stable interfaces and contracts before concrete adapters.
- Domain purity: domain logic must not depend on infrastructure details.
- Incremental vertical slices: each capability is delivered end-to-end with tests and observability.
- Backward-compatible evolution: additive changes within major versions; explicit migration for breaking changes.
- Deterministic behavior first: workflows and execution state transitions must be reproducible and testable.
- Security and policy by default: no bypass path for auth, policy, or tenant isolation.
- Observability as a feature: metrics, traces, logs, and audit emitted as part of completion criteria.
- Prefer composition over inheritance: behavior assembled from small collaborators.
- Maintainability over cleverness: explicit design beats hidden behavior.

---

## 2. Repository Strategy
Repository model: monorepo with domain-oriented boundaries, aligned to approved project structure.

Top-level modules and intent:
- docs: product, architecture, review, playbook, ADRs.
- platform: shared contracts and cross-cutting libraries.
- services: control-plane and execution-plane service implementations.
- sdk: developer-facing SDKs for agents, tools, and policies.
- connectors: tool and integration plugin implementations.
- web: console frontend and backend-for-frontend.
- infra: deployment and platform runtime configuration.
- tests: cross-module contract, integration, and e2e suites.

Boundary rules:
- services may depend on platform contracts and libraries.
- services must not depend on each other through shared internal code; use APIs/events/contracts.
- connectors may depend on tool SDK and shared contracts only.
- web must call public APIs only.
- domain code in services cannot import infrastructure adapters.

Ownership model:
- each service has a designated owner.
- platform shared contracts require explicit steward approval for breaking changes.
- connectors require security review ownership before publication.

---

## 3. Dependency Graph
Implementation modules (logical):
- platform/contracts
- platform/errors
- platform/config
- platform/security-abstractions
- platform/telemetry
- platform/events
- platform/validation
- platform/testing-kit
- services/workflow
- services/registry
- services/policy
- services/authz
- services/execution-orchestrator
- services/task-dispatcher
- services/worker-runtime
- services/approval
- services/scheduler
- services/connector-router
- services/memory
- services/analytics
- services/audit
- services/admin
- sdk/agent
- sdk/tool
- sdk/policy
- connectors/*
- web/bff
- web/console

Dependency direction:
- platform/contracts -> none
- platform/errors/config/security/telemetry/events/validation -> platform/contracts
- platform/testing-kit -> platform/contracts and platform/events
- services/* domain layer -> platform/contracts/errors/validation
- services/* infrastructure adapters -> platform/security/telemetry/events/config
- sdk/* -> platform/contracts/errors/validation
- connectors/* -> sdk/tool and platform/contracts
- web/bff -> public APIs only
- web/console -> web/bff and public API contracts

Must-never-depend pairs:
- services/execution-orchestrator must never import connector implementations directly.
- domain layers must never import database or messaging client libraries.
- connectors must never import service internals.
- web must never import service runtime packages.

Implementation prerequisite set:
- platform/contracts, platform/errors, platform/events, platform/validation implemented first.

---

## 4. Recommended Build Order

### Stage 0: Contract and Governance Bootstrap
Why first:
- all other modules depend on stable contracts.

Deliver:
- API contract artifacts
- event schemas and naming contracts
- workflow schema and validation spec
- architecture boundary lint rules

Enables:
- parallel service implementation without contract drift.

### Stage 1: Foundation Layer
Why first:
- every service needs consistent config, error model, telemetry, and security abstractions.

Deliver:
- shared config system
- structured error hierarchy
- logging and trace propagation package
- policy and auth context abstractions
- idempotency and retry utility contracts

Enables:
- uniform reliability and observability behavior.

### Stage 2: Persistence and Messaging Infrastructure Adapters
Why first:
- runtime services cannot function without durable state and event transport.

Deliver:
- repository interfaces and base adapters
- outbox/inbox primitives
- partitioning and tenant predicate enforcement helpers
- event publisher and consumer base framework

Enables:
- execution state machine and workflow lifecycle services.

### Stage 3: Core Control-Plane Services
Why now:
- authoring and governance must exist before runtime traffic.

Deliver:
- workflow service
- registry service
- policy service
- authz service
- admin service

Enables:
- publishable workflow definitions and governed component lifecycle.

### Stage 4: Core Execution Plane
Why now:
- platform differentiator depends on durable orchestration.

Deliver:
- execution orchestrator
- task dispatcher
- worker runtime
- scheduler
- approval service

Enables:
- real workflow execution with retries, approvals, and controls.

### Stage 5: Tool and Memory Subsystems
Why now:
- execution quality and integrations depend on them, but orchestrator core must be stable first.

Deliver:
- connector router
- memory service
- baseline connectors
- tool SDK and plugin runtime

Enables:
- enterprise use-case completion paths.

### Stage 6: Audit, Analytics, and Observability Surfaces
Why now:
- production readiness and KPI verification require these.

Deliver:
- audit service pipeline
- analytics aggregation service
- dashboards and replay APIs

Enables:
- reliability operations and governance evidence.

### Stage 7: Web and BFF Surfaces
Why now:
- UI should consume stable APIs, not drive core architecture decisions.

Deliver:
- BFF endpoints
- console flows for workflow, execution, approvals, observability

Enables:
- broad user adoption.

### Stage 8: Hardening and Scale Validation
Why last:
- final quality pass against non-functional and enterprise readiness targets.

Deliver:
- load tests, fault injection, DR drills
- security penetration checks
- contract compatibility matrix checks

Enables:
- implementation sign-off for release readiness.

---

## 5. Foundation Layer
Must exist before business logic:
- Common contract package:
  - IDs, tenant scopes, pagination objects, policy and decision DTOs.
- Unified error package:
  - typed exceptions, error codes, mapping to API error envelope.
- Configuration package:
  - environment-safe config loading, schema validation, secret reference resolution hooks.
- Telemetry package:
  - logger wrapper, metrics facade, trace context propagation helpers.
- Security abstractions:
  - principal context, authorization evaluator interface, tenant scope guard.
- Event model package:
  - canonical event envelope, schema registry client interface, publisher and subscriber contracts.
- Validation package:
  - workflow schema validation entry points, contract validation helpers.
- Testing kit:
  - test doubles for repositories, event bus, policy engine, time provider.

Completion criteria for foundation:
- every shared package has API docs and test coverage.
- cross-package circular dependencies are zero.

---

## 6. Domain Layer
Domain implementation rules:
- model domain aggregates explicitly:
  - workflow, workflow version, execution, step attempt, approval request, component version, policy decision.
- enforce invariants inside domain entities, not in handlers.
- domain services contain business policies only.
- repositories are interfaces defined in domain or application boundary packages.
- domain events are emitted as facts; adapters publish them.

Boundary enforcement:
- no database annotations or messaging client code in domain classes.
- no HTTP-specific concerns in domain logic.

Ownership:
- workflow domain owned by workflow and execution teams jointly.
- registry and policy domains owned by platform governance team.
- approval domain owned by operations workflow team.

---

## 7. Service Layer
Service implementation rules:
- application services orchestrate use-cases and call domain operations.
- service-to-service interaction:
  - synchronous for command/query needing immediate confirmation.
  - asynchronous for lifecycle propagation, analytics, and notifications.
- each service defines:
  - input boundary DTOs
  - output boundary DTOs
  - use-case handlers
  - event handlers

What belongs in services:
- use-case orchestration
- transaction boundaries
- policy enforcement checkpoints
- idempotency handling

What stays outside services:
- raw transport serialization details
- infrastructure vendor-specific logic in core application layer
- duplicated cross-service business rules

---

## 8. Interface Strategy
Interfaces are created first to lock behavioral contracts and enable parallel implementation.

Core interfaces to define before concrete classes:
- WorkflowExecutor
- WorkflowDefinitionRepository
- WorkflowValidator
- ExecutionRepository
- ExecutionStateMachine
- TaskScheduler
- TaskDispatcher
- WorkerTaskHandler
- AgentRuntime
- PromptProvider
- ModelRouter
- ToolRuntime
- ToolPluginLoader
- MemoryProvider
- MemoryCompressor
- KnowledgeRetriever
- PolicyEngine
- AuthorizationEvaluator
- ApprovalProvider
- EventPublisher
- EventSubscriber
- OutboxPublisher
- AuditSink
- MetricsRecorder
- TraceContextPropagator

Rules:
- one interface, one responsibility.
- interfaces must use domain or contract DTOs only.
- avoid interface pollution from speculative methods.

---

## 9. Coding Standards
Mandatory standards:
- SOLID for class and module design.
- Clean Architecture layering in every service.
- Hexagonal boundaries with explicit ports and adapters.
- Constructor injection for dependencies.
- Immutable DTOs for inter-layer and inter-service contracts.
- No shared mutable global state.
- Structured logging only.
- Error codes mandatory for all exceptions crossing boundaries.
- Naming conventions:
  - interfaces as capability nouns.
  - handlers as verb-oriented use-case names.
  - events as domain.entity.action versioned names.
- package organization by domain capability, then layer.

Code review standards:
- reject cross-layer leaks.
- reject hidden side effects.
- reject undeclared retries.

---

## 10. Design Patterns
Pattern guidance by subsystem:
- Strategy:
  - retry policy behavior, model routing policies, join strategies.
- Factory:
  - handler creation by workflow step type, connector runtime creation by plugin type.
- Builder:
  - workflow execution context assembly and API response envelope construction.
- Adapter:
  - external systems, storage engines, and model providers.
- Decorator:
  - telemetry, retries, authorization checks around core handlers.
- Command:
  - start, pause, resume, cancel, and approval action requests.
- Observer:
  - event subscribers for analytics and audit fan-out.
- Chain of Responsibility:
  - policy evaluation and request validation pipelines.
- State Pattern:
  - execution and approval lifecycle state transitions.
- Template Method:
  - standard task execution flow with step-specific hooks.

Pattern constraints:
- avoid pattern layering that obscures call flow.
- only apply pattern where it reduces complexity in current scope.

---

## 11. Testing Strategy
Testing layers and mandatory coverage:

Unit testing:
- domain invariants
- state transition rules
- retry classifiers
- validation logic

Integration testing:
- repository adapters
- outbox and inbox behavior
- event publication and consumption paths
- policy checkpoint enforcement

Contract testing:
- API request and response schema compatibility
- event schema compatibility across producer and consumer pairs
- SDK contract tests for agent and tool interfaces

Workflow testing:
- deterministic execution for sequential, parallel, and conditional paths
- loop guardrails and timeout behavior
- subworkflow interface mapping correctness

Agent testing:
- input/output schema adherence
- policy-constrained tool access
- model routing fallback behavior

Tool testing:
- plugin lifecycle validation
- sandbox isolation behavior
- connector retry and circuit breaker behavior

Performance testing:
- trigger-to-start latency under load
- queue backlog behavior and fairness
- execution throughput and failure-rate thresholds

End-to-end testing:
- representative PRD use cases from trigger to outcome
- approvals and audit evidence trail completeness

Release blocking test gates:
- failing contract compatibility
- tenant isolation regression
- execution state-machine determinism regression
- security control regression

---

## 12. Error Handling Strategy
Error hierarchy:
- DomainError
- ValidationError
- AuthorizationError
- PolicyDeniedError
- ConflictError
- DependencyFailureError
- TimeoutError
- RetryExhaustedError
- InfrastructureError

Retry behavior:
- recoverable errors:
  - transient dependency failures, timeouts, rate limits.
- non-recoverable errors:
  - contract violations, policy denial, invalid state transitions.

Rules:
- retries must be declared by policy and observable.
- every failed operation logs structured error with correlation identifiers.
- user-facing errors return stable code and actionable message.
- internal details remain masked from public APIs.

---

## 13. Development Rules
Non-negotiable rules:
- Never skip tests for production code.
- Never bypass interfaces with direct adapter calls from domain logic.
- Never introduce circular dependencies.
- Never duplicate business logic across services.
- Never violate architecture boundaries.
- Never hardcode environment configuration or secrets.
- Never merge without contract compatibility checks.
- Never add runtime behavior without telemetry.
- Keep components reusable and tenant-aware by default.
- Preserve backward compatibility within major versions.

---

## 14. Definition of Done
A module is complete only when all are true:
- Code quality:
  - passes lint and static analysis.
  - architecture boundary checks pass.
- Tests:
  - required unit, integration, and contract tests pass.
- Documentation:
  - module README and public interface docs updated.
- Observability:
  - logs, metrics, traces, and relevant events emitted.
- Error handling:
  - typed errors mapped to stable boundary codes.
- Security:
  - auth, policy, tenant checks enforced.
  - secret-safe handling verified.
- Performance:
  - module-specific SLO targets validated in test environment.
- Review readiness:
  - code reviewed by owner.
  - risk notes and rollback strategy documented.

---

## 15. Future Contributors Guide
Adding a new agent:
1. Define or extend input and output contracts.
2. Implement against AgentRuntime interface.
3. Add policy and model constraints metadata.
4. Add contract, scenario, and regression tests.
5. Register and promote through registry lifecycle.

Adding a new tool:
1. Implement tool plugin contract via tool SDK.
2. Declare capabilities, auth mode, retry safety, and idempotency metadata.
3. Add sandbox and security validation tests.
4. Publish through plugin approval lifecycle.

Adding a new workflow node type:
1. Extend workflow schema and validator.
2. Add handler interface and runtime executor integration.
3. Add state-machine transition tests and replay tests.
4. Update docs and ADR if semantics affect architecture.

Adding a new service:
1. Define service boundary and owning team.
2. Define API and event contracts first.
3. Add service to dependency graph and boundary checks.
4. Include telemetry, policy, and security hooks by default.

Extending APIs:
1. Additive changes only within major version.
2. Update contract tests and compatibility matrix.
3. Provide pagination and filtering safeguards for new list endpoints.

Adding integrations:
1. Prefer connector plugin over core code changes.
2. Enforce policy and secret resolution path.
3. Add resilience behavior tests.

Introducing new persistence layers:
1. Add adapter through repository interfaces.
2. Validate tenant isolation and migration implications.
3. Update database or architecture documents before rollout.

---

## 16. Implementation Guardrails
Mistakes to avoid:
- Breaking abstraction boundaries between domain and infrastructure.
- Embedding workflow semantics in ad hoc service logic.
- Tight coupling between orchestrator and specific connector implementations.
- Hidden mutable state in singleton components.
- Unowned modules or unclear event authority.
- Overengineering early with unnecessary service fragmentation.
- Premature optimization without measured bottlenecks.
- Leaky policy or authorization bypass paths.

Guardrail enforcement:
- architecture lint checks
- contract CI checks
- dependency cycle detection
- mandatory reviewer checklist

---

## 17. AI-Assisted Development Guidelines
All AI-assisted implementation prompts must obey:
- Always follow approved architecture and ADRs.
- Never refactor unrelated modules in the same change.
- Keep each change focused on one module or one coherent capability.
- Update docs before code when architecture-affecting changes are needed.
- Preserve backward compatibility unless an approved major-version change exists.
- Explain architectural deviations in prompt output before implementation.
- Do not invent new cross-service dependencies without updating dependency graph.
- Include tests and observability changes in the same implementation change.
- Never bypass security, policy, tenant, or audit controls for convenience.
- Ensure generated code remains deterministic and reviewable.

AI prompt structure recommendation:
1. Target module and objective.
2. Relevant contracts and interfaces.
3. Acceptance criteria and tests.
4. Boundaries and non-goals.
5. Required docs to update.

---

## 18. Implementation Risk Register
Primary implementation risks and mitigations:
- Risk: contract drift across concurrent teams.
  - Mitigation: contract-first CI gates and consumer-driven tests.
- Risk: hidden complexity in execution state machine.
  - Mitigation: explicit transition tables and deterministic replay tests.
- Risk: multi-tenant leakage through query mistakes.
  - Mitigation: tenant predicate enforcement, row-level access tests, release-blocking isolation suite.
- Risk: plugin ecosystem quality variance.
  - Mitigation: signed plugin checks, certification tests, staged rollout policies.
- Risk: operational overload from too many deployable units too early.
  - Mitigation: follow Version 1 consolidation plan and split only by defined criteria.

---

## 19. Final Review Checklist for Every Implementation Prompt
Before code generation begins, verify:
1. Target aligns to approved architecture and playbook section.
2. Required interfaces exist or are created first.
3. Dependency direction is valid.
4. Test scope is defined.
5. Observability and error handling are included.
6. Security and policy constraints are included.
7. No unrelated module edits are included.

Before marking complete, verify:
1. all tests and checks pass.
2. contracts and docs are updated.
3. no boundary violations were introduced.
4. rollout and rollback notes are present for operationally significant changes.

---

## Final Alignment Statement
This playbook is fully aligned with:
- product requirements
- system architecture and engineering design package
- architecture review corrections and required changes

Implementation must follow this playbook as the definitive engineering execution guide.
