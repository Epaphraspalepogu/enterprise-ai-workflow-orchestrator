# Service Design

## 1. Purpose
This document defines each backend service, its responsibilities, boundaries, API surface, event contracts, dependencies, scaling strategy, and failure handling.

## 2. Service Inventory
| Service | Primary Domain | Plane |
|---|---|---|
| API Gateway | Edge routing, authn integration, rate limiting | Control |
| UI Backend Service | UI aggregation and query optimization | Control |
| Workflow Service | Workflow definitions, versioning, promotion | Control |
| Registry Service | Agents, tools, prompts, templates metadata | Control |
| Policy Service | Policy authoring, evaluation orchestration | Control |
| Authorization Service | RBAC and permission evaluation | Control |
| Execution Orchestrator Service | Execution state machine and lifecycle | Execution |
| Task Dispatcher Service | Runnable task scheduling | Execution |
| Worker Runtime Service | Step execution (agent/tool/system tasks) | Execution |
| Approval Service | Approval inbox, SLA, decisions | Execution |
| Scheduler Service | Time triggers, delayed retries, cron | Execution |
| Connector Router Service | Secure invocation routing to integrations | Execution |
| Memory Service | Memory read/write abstractions and retention | Execution |
| Knowledge Service | Retrieval metadata and source governance | Control/Execution |
| Audit Service | Immutable audit event pipeline | Control |
| Analytics Service | Usage, cost, and KPI aggregations | Control |
| Notification Service | Human notification delivery | Execution |
| Admin Service | Workspace/project/env management | Control |

## 3. Detailed Service Specifications

### 3.1 API Gateway
- Responsibility:
  - Unified API entry point
  - Identity token validation and propagation
  - Request throttling and basic threat protection
- Public APIs:
  - Pass-through route groups for platform APIs
- Events published:
  - gateway.request.denied
- Events consumed:
  - none
- Dependencies:
  - Identity provider metadata, authorization service
- Scaling strategy:
  - Horizontal scale by RPS and latency
- Failure scenarios:
  - IdP outage causes token validation degradation
  - Mitigation: short-lived key cache and controlled fail-closed behavior

### 3.2 Workflow Service
- Responsibility:
  - Workflow CRUD, validation, versioning, promotion state management
- Internal components:
  - Definition validator
  - Version manager
  - Promotion policy adapter
- Public APIs:
  - Workflow create/update/get/list
  - Version publish/promote/deprecate
- Events published:
  - workflow.created
  - workflow.version.published
  - workflow.promoted
- Events consumed:
  - policy.updated
- Dependencies:
  - Metadata DB, policy service, authorization service
- Scaling strategy:
  - Read-heavy horizontal scaling with cache
- Failure scenarios:
  - Validation backlog under high load
  - Mitigation: async validation queue with status callbacks

### 3.3 Registry Service
- Responsibility:
  - Manage metadata and lifecycle for agents/tools/prompts/templates
- Internal components:
  - Artifact metadata store
  - Dependency graph index
  - Deprecation advisor
- Public APIs:
  - Register/list/get/update components
  - Approve/deprecate/replace component versions
- Events published:
  - registry.component.approved
  - registry.component.deprecated
- Events consumed:
  - workflow.version.published
- Dependencies:
  - Metadata DB, policy service
- Scaling strategy:
  - Moderate write, high read; cache index aggressively

### 3.4 Policy Service
- Responsibility:
  - Policy lifecycle and policy decision orchestration
- Internal components:
  - Policy store
  - Policy decision cache
  - Decision audit emitter
- Public APIs:
  - Evaluate policy for design/deploy/runtime actions
  - Policy CRUD and simulation
- Events published:
  - policy.decision.made
  - policy.updated
- Events consumed:
  - workflow.created
  - execution.step.requested
- Dependencies:
  - Policy DB, authorization, audit service
- Scaling strategy:
  - CPU-bound eval workers; horizontal autoscaling
- Failure scenarios:
  - Policy store latency spike
  - Mitigation: bounded cached decisions for low-risk operations

### 3.5 Execution Orchestrator Service
- Responsibility:
  - Own execution state transitions and durable checkpoints
- Internal components:
  - State machine engine
  - Checkpoint manager
  - Retry coordinator
- Public APIs:
  - Start, pause, resume, cancel, query execution
- Events published:
  - execution.created
  - execution.state.changed
  - execution.completed
  - execution.failed
- Events consumed:
  - task.completed
  - task.failed
  - approval.decided
  - scheduler.timer.fired
- Dependencies:
  - Execution DB, Kafka, task dispatcher, approval service
- Scaling strategy:
  - Sharded by execution id hash; leader-election per shard
- Failure scenarios:
  - Duplicate command processing
  - Mitigation: idempotency keys and optimistic locking

### 3.6 Task Dispatcher Service
- Responsibility:
  - Convert runnable graph nodes into dispatchable tasks
- Internal components:
  - Dependency resolver
  - Queue publisher
  - Priority scheduler
- Public APIs:
  - Internal command API from orchestrator
- Events published:
  - task.dispatched
- Events consumed:
  - execution.state.changed
- Dependencies:
  - Kafka, execution graph cache
- Scaling strategy:
  - Horizontally scaled stateless service

### 3.7 Worker Runtime Service
- Responsibility:
  - Execute step handlers for agent/tool/system steps
- Internal components:
  - Step handler runtime
  - Sandbox/security guard
  - Result normalizer
- Public APIs:
  - Internal only
- Events published:
  - task.started
  - task.completed
  - task.failed
- Events consumed:
  - task.dispatched
- Dependencies:
  - Connector router, memory service, model gateway, secrets provider
- Scaling strategy:
  - Separate worker pools by task class and tenant tier
- Failure scenarios:
  - Third-party API outage
  - Mitigation: circuit breakers, retries, compensation path invocation

### 3.8 Approval Service
- Responsibility:
  - Manage approval tasks, decisions, escalations, SLA tracking
- Public APIs:
  - List pending approvals
  - Approve/reject/escalate
- Events published:
  - approval.requested
  - approval.approved
  - approval.rejected
  - approval.escalated
- Events consumed:
  - execution.step.waiting_for_approval
- Dependencies:
  - Execution DB, notification service, authorization service
- Scaling strategy:
  - Read/write scale by queue depth and tenant volume

### 3.9 Scheduler Service
- Responsibility:
  - Cron workflows, delayed retries, timeout timers
- Public APIs:
  - Schedule trigger registration
  - Timer management
- Events published:
  - scheduler.trigger.fired
  - scheduler.timer.fired
- Dependencies:
  - Scheduler store, Kafka
- Failure scenarios:
  - Clock drift and duplicate timer fire
  - Mitigation: lease-based ownership and dedupe keys

### 3.10 Connector Router Service
- Responsibility:
  - Safe egress control and routing for external systems
- Public APIs:
  - Internal invocation endpoint
- Events published:
  - connector.call.completed
  - connector.call.failed
- Dependencies:
  - Secrets manager, policy service, egress policy
- Scaling strategy:
  - Partition by connector type and throughput class

### 3.11 Memory Service
- Responsibility:
  - Unified memory abstraction for execution/workflow/project scopes
- Public APIs:
  - Put/get/search memory artifacts
  - Retention lifecycle operations
- Events published:
  - memory.object.created
  - memory.object.expired
- Dependencies:
  - Relational store, vector store, object store, cache

### 3.12 Analytics Service
- Responsibility:
  - Aggregate technical and business metrics, costs, usage
- Public APIs:
  - Dashboard and report queries
- Events consumed:
  - execution and task lifecycle events, model usage events
- Scaling strategy:
  - Stream processing and periodic materialized views

## 4. Cross-Service Failure Scenarios
| Scenario | Blast Radius | Mitigation |
|---|---|---|
| Kafka degraded | High | Backpressure, local outbox buffering, degraded non-critical features |
| Execution DB latency spike | High | Queue intake throttling, priority lanes, autoscaling read replicas |
| Policy service unavailable | Medium to High | Fail-closed for protected actions, fail-open only for approved low-risk read operations |
| External connector outage | Medium | Circuit breaker, retry with backoff, compensation workflows |
| Identity provider outage | Medium | Short TTL token verification cache, strict session expiry |

## 5. Extensibility Strategy
- New services must publish domain events and expose versioned APIs
- Service contracts are interface-first and backward compatible within major versions
- Plugin and connector contracts are managed as explicit product interfaces
- Cross-cutting concerns are provided by platform libraries: telemetry, authz, idempotency, retry policy

## 6. Version 1 Deployment Consolidation Plan
Logical boundaries remain unchanged, but initial deployment complexity is reduced through consolidation:
- workflow service and registry service can run as one deployable unit
- approval service and notification service can run as one deployable unit
- analytics aggregation and audit export adapters can run as one deployable unit

Exit criteria for splitting into independent services:
- sustained CPU or memory contention across domains
- independent scaling needs exceed 3x variance for 2 consecutive quarters
- release cadence conflicts across owning teams

## 7. Ownership and Event Authority Model
To prevent ambiguous ownership:
- execution orchestrator is the system of record for execution lifecycle events
- approval service is the system of record for approval lifecycle events
- policy service is the system of record for policy decision events
- audit service is the sink of record for compliance evidence, not the source of business events

Event authority conflicts are resolved by rejecting non-authoritative producers for protected event families.
