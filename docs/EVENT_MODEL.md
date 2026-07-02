# Event Model

## 1. Purpose
Define the event-driven architecture for workflow orchestration, service decoupling, replayability, and observability.

## 2. Event Design Principles
- Domain events describe facts, not commands
- Immutable event payloads
- Explicit schema version per event type
- Correlation id and trace id mandatory
- Tenant id and project scope mandatory for isolation and filtering

## 3. Event Taxonomy
| Category | Description |
|---|---|
| Workflow Lifecycle | Workflow created, published, promoted, deprecated |
| Execution Lifecycle | Execution created, queued, started, paused, resumed, completed, failed |
| Task Lifecycle | Task dispatched, started, completed, failed, retried |
| Approval Lifecycle | Approval requested, approved, rejected, escalated, expired |
| Policy Events | Policy evaluated, denied, overridden |
| Registry Events | Component registered, approved, deprecated |
| Connector Events | Tool call started, succeeded, failed, rate-limited |
| Security and Audit Events | Access denied, role changed, secret access audited |
| Analytics Events | Cost recorded, token usage measured, KPI updated |

## 4. Event Naming Convention
Format:
- domain.entity.action.vMajor

Examples:
- workflow.version.published.v1
- execution.lifecycle.started.v1
- task.lifecycle.failed.v1
- approval.lifecycle.escalated.v1

## 5. Event Envelope
```json
{
  "eventId": "evt_123",
  "eventName": "execution.lifecycle.started.v1",
  "occurredAt": "2026-07-02T12:34:56Z",
  "tenantId": "ten_1",
  "workspaceId": "ws_1",
  "projectId": "proj_1",
  "correlationId": "corr_77",
  "traceId": "trace_9a",
  "producer": "execution-orchestrator",
  "schemaVersion": 1,
  "payload": {}
}
```

## 6. Kafka Topic Model
| Topic | Producers | Consumers | Notes |
|---|---|---|---|
| workflow.lifecycle.v1 | workflow service | audit, analytics, cache invalidation | Low to medium throughput |
| execution.lifecycle.v1 | execution orchestrator | analytics, audit, notifications | High throughput |
| task.lifecycle.v1 | dispatcher and workers | orchestrator, analytics | Very high throughput |
| approval.lifecycle.v1 | approval service | orchestrator, notifications, audit | Medium throughput |
| policy.decisions.v1 | policy service | audit, workflow service, execution orchestrator | Medium throughput |
| connector.calls.v1 | connector router | analytics, reliability monitor | Medium to high throughput |
| security.audit.v1 | gateway and authz services | audit service, SIEM sink | High criticality |

Partitioning strategy:
- Key by tenant_id + execution_id for execution and task topics
- Key by tenant_id + resource_id for governance topics

## 7. Retry and Dead-Letter Strategy
- Consumer retries with exponential backoff
- Retry topic suffix: .retry.N
- Dead-letter topic suffix: .dlq
- DLQ handling workflow includes classification, alerting, and replay tooling

Example:
- execution.lifecycle.v1.retry.1
- execution.lifecycle.v1.retry.2
- execution.lifecycle.v1.dlq

## 8. Event Versioning and Evolution
- Additive fields only within major version
- Breaking changes require new event name major version
- Consumers must declare supported versions
- Dual-publish strategy for migrations when necessary

## 9. Correlation and Tracing Model
Required identifiers:
- correlationId: groups events across end-to-end workflow request
- traceId: distributed tracing span lineage
- causationId: immediate parent event id

Tracing requirements:
- Every emitted event must include current trace context
- Span links required for async transitions

## 10. Event Flow Overview
```mermaid
flowchart LR
    A[API Trigger] --> B[execution.lifecycle.created]
    B --> C[task.lifecycle.dispatched]
    C --> D[task.lifecycle.started]
    D --> E[task.lifecycle.completed]
    E --> F{More Steps?}
    F -- yes --> C
    F -- approval --> G[approval.lifecycle.requested]
    G --> H[approval.lifecycle.approved]
    H --> C
    F -- no --> I[execution.lifecycle.completed]
```

## 11. Governance and Compliance Events
Critical events replicated to immutable audit sink:
- policy decision and override events
- approval decisions
- promotion and deployment events
- privileged access and role-change events

## 12. Failure Scenarios and Mitigations
| Scenario | Risk | Mitigation |
|---|---|---|
| Consumer lag spike | stale dashboards and delayed actions | autoscale consumers and prioritize critical groups |
| Poison message | repeated consumer crash | schema validation and DLQ diversion |
| Event schema drift | consumer breakage | schema registry compatibility checks in CI |
| Duplicate events | double-processing side effects | idempotent consumer keys and dedupe tables |
