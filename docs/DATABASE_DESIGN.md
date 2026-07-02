# Database Design

## 1. Purpose
Define logical and physical persistence strategy for control-plane metadata, execution durability, analytics, and audit evidence.

## 2. Data Store Strategy
| Data Type | Store Choice | Rationale |
|---|---|---|
| Transactional metadata | PostgreSQL | Strong consistency and relational integrity |
| Execution state and checkpoints | PostgreSQL | Durable state machine transitions |
| Event stream transport | Kafka | High-throughput decoupling and replay |
| Short-term cache | Redis | Low-latency hot-path access |
| Large artifacts and payloads | Object storage | Cost-efficient durable blob storage |
| Semantic embeddings | Vector database | Similarity retrieval for memory and knowledge |
| Analytics materializations | Columnar warehouse or PostgreSQL rollups | Dashboard performance and historical trend analysis |

## 3. Core Entity Model
Key entities:
- tenant
- workspace
- project
- environment
- workflow
- workflow_version
- workflow_trigger
- workflow_template
- execution
- execution_step
- approval_request
- approval_decision
- agent_definition
- tool_definition
- prompt_definition
- component_version_dependency
- memory_object
- knowledge_source
- policy_definition
- policy_decision_log
- audit_event
- connector_call_log

## 4. Entity Relationship Diagram
```mermaid
erDiagram
    TENANT ||--o{ WORKSPACE : contains
    WORKSPACE ||--o{ PROJECT : contains
    PROJECT ||--o{ ENVIRONMENT : has
    PROJECT ||--o{ WORKFLOW : owns
    WORKFLOW ||--o{ WORKFLOW_VERSION : versions
    WORKFLOW_VERSION ||--o{ WORKFLOW_TRIGGER : binds
    WORKFLOW_VERSION ||--o{ EXECUTION : executes
    EXECUTION ||--o{ EXECUTION_STEP : includes
    EXECUTION ||--o{ APPROVAL_REQUEST : may_create
    APPROVAL_REQUEST ||--o{ APPROVAL_DECISION : records
    PROJECT ||--o{ AGENT_DEFINITION : catalogs
    PROJECT ||--o{ TOOL_DEFINITION : catalogs
    PROJECT ||--o{ PROMPT_DEFINITION : catalogs
    WORKFLOW_VERSION ||--o{ COMPONENT_VERSION_DEPENDENCY : references
    EXECUTION ||--o{ MEMORY_OBJECT : generates
    PROJECT ||--o{ KNOWLEDGE_SOURCE : governs
    WORKSPACE ||--o{ POLICY_DEFINITION : defines
    EXECUTION ||--o{ POLICY_DECISION_LOG : emits
    WORKSPACE ||--o{ AUDIT_EVENT : records
```

## 5. Table Design Guidance
### 5.1 Mandatory Fields Across Transactional Tables
- id (UUID)
- tenant_id
- workspace_id
- project_id where applicable
- created_at
- updated_at
- created_by
- version for optimistic locking

### 5.2 Execution Tables
execution:
- execution_id
- workflow_version_id
- status
- start_time
- end_time
- current_step_pointer
- retry_count
- correlation_id
- trace_id

execution_step:
- execution_step_id
- execution_id
- step_id
- step_type
- status
- attempt
- started_at
- ended_at
- error_code
- output_ref

### 5.3 Audit and Policy Tables
audit_event:
- event_id
- actor_id
- actor_type
- action
- resource_type
- resource_id
- timestamp
- reason
- immutable_hash

policy_decision_log:
- decision_id
- policy_id
- subject_type
- subject_id
- decision
- context_snapshot_ref
- decided_at

## 6. Indexing Strategy
Primary indexes:
- execution by tenant_id, project_id, status, start_time desc
- execution_step by execution_id, step_id, attempt desc
- workflow_version by workflow_id, status, version desc
- approval_request by assignee_group, status, sla_due_at
- audit_event by tenant_id, timestamp desc, action

Secondary indexes:
- policy decisions by subject_id and timestamp
- registry artifacts by tags and status using GIN indexes

## 7. Partitioning Strategy
- Time partition execution and audit tables by month
- Partition key includes tenant_id for high-scale deployments
- Archive old partitions to cold storage based on retention policies

## 8. Persistence and Consistency Patterns
- Strong consistency for workflow and execution state mutations
- Outbox table pattern for reliable event publishing
- Inbox dedupe table for idempotent event consumers
- Soft delete for metadata entities with retention-aware hard purge jobs

## 9. Audit Storage Design
- Immutable append-only audit table with hash chaining
- Periodic export to compliance archive
- Tamper-evidence verification job

## 10. Versioning Strategy
- Immutable version tables for workflow, agent, tool, prompt definitions
- Semantic versioning metadata and compatibility flags
- Dependency map table for impact analysis before deprecation or promotion

## 11. Data Retention Model
| Data Class | Default Retention | Notes |
|---|---|---|
| Execution metadata | 180 days | Configurable by tenant policy |
| Step-level detailed logs | 90 days hot, archived after | Tiered storage |
| Audit events | 1 to 7 years based on policy | Immutable |
| Memory objects | Policy-driven by scope and sensitivity | Purge auditable |
| Analytics aggregates | 2 years | Used for trend and ROI analysis |

## 12. Migration and Evolution
- Backward-compatible additive schema changes preferred
- Destructive changes require dual-write or online migration strategy
- Schema version registry maintained for workflow and execution payload compatibility

## 13. Multi-Tenant Data Isolation Enforcement
Mandatory enforcement controls:
- Row-level access policies on all tenant-scoped tables
- Composite primary or unique keys include tenant_id for critical entities
- Query libraries enforce tenant predicate injection by default
- Cross-tenant administrative queries require elevated audited paths

Data leakage prevention:
- Automated tests for tenant isolation on all repository modules
- Static query linting to detect missing tenant predicates

## 14. Scaling and Sharding Roadmap
Phase 1:
- Single primary relational cluster with read replicas and partitioned hot tables

Phase 2:
- Tenant hash-based shard groups for execution-heavy tables

Phase 3:
- Regional data placement for residency-sensitive tenants with federated query layer

Sharding trigger indicators:
- sustained storage growth beyond operational threshold
- p95 query latency degradation despite indexing and partition tuning
- write amplification from high-concurrency execution updates
