# System Architecture

## 1. Purpose and Scope
This document defines the end-to-end technical architecture for the Enterprise AI Workflow Control Plane. It describes system boundaries, runtime topology, deployment patterns, and communication models required to satisfy the approved PRD.

This design covers:
- Control-plane and data-plane decomposition
- Service boundaries and interactions
- Multi-tenant isolation strategy
- Cloud-native runtime model
- Reliability, security, and observability foundations

This design does not include implementation code.

## 2. Architectural Principles
- Domain-driven decomposition by product capability boundaries
- Clean architecture at service level with strict interface boundaries
- Hexagonal service design with adapters for storage, messaging, identity, and external tools
- Event-driven integration for loose coupling and replayability
- Policy-first governance enforced at design-time, deploy-time, and runtime
- Stateless control services; stateful workflow execution via durable persistence
- Tenant-aware isolation at identity, data, queue, and policy layers
- Cloud-native horizontal scalability and failure containment

## 3. High-Level Architecture
The platform is split into two logical planes:
- Control Plane: Authoring, governance, registry, policy, analytics, administration
- Execution Plane: Workflow execution, task scheduling, approvals, retries, connector invocation

```mermaid
flowchart LR
    U[Users and Systems] --> G[API Gateway]
    G --> CP[Control Plane Services]
    G --> EP[Execution Plane Services]

    CP --> DB1[(PostgreSQL Control Metadata)]
    CP --> K[(Kafka Event Bus)]
    CP --> C[(Redis Cache)]

    EP --> DB2[(PostgreSQL Execution Store)]
    EP --> K
    EP --> VS[(Vector Store)]
    EP --> C

    EP --> EXT[External Tools and Enterprise Systems]
    CP --> OBS[Observability Stack]
    EP --> OBS
```

## 4. System Context Diagram
```mermaid
flowchart TB
    subgraph Enterprise
      Users[Developers Admins Approvers Operators]
      IdP[Enterprise Identity Provider]
      Sec[Enterprise Secrets Manager]
      Apps[ERP CRM ITSM Ticketing Messaging]
      SIEM[SIEM and Compliance Systems]
    end

    subgraph Platform
      API[API Gateway]
      UI[Web Console]
      Services[Platform Services]
      Runtime[Execution Runtime]
      Data[(Platform Data Stores)]
      Events[(Kafka)]
    end

    Users --> UI
    Users --> API
    API --> Services
    Services --> Runtime
    Services --> Data
    Runtime --> Data
    Services --> Events
    Runtime --> Events

    API --> IdP
    Services --> Sec
    Runtime --> Apps
    Services --> SIEM
```

## 5. Container Diagram
```mermaid
flowchart LR
    subgraph Edge
      APIGW[API Gateway]
      BFF[UI Backend]
    end

    subgraph Control Plane
      WorkflowSvc[Workflow Service]
      RegistrySvc[Registry Service]
      PolicySvc[Policy Service]
      AuthzSvc[Authorization Service]
      AnalyticsSvc[Analytics Service]
      AuditSvc[Audit Service]
      AdminSvc[Admin Service]
    end

    subgraph Execution Plane
      ExecOrch[Execution Orchestrator]
      TaskDispatcher[Task Dispatcher]
      WorkerPool[Worker Pool]
      ApprovalSvc[Approval Service]
      SchedulerSvc[Scheduler Service]
      ConnectorRouter[Connector Router]
    end

    subgraph Data
      PgMeta[(PostgreSQL Metadata)]
      PgExec[(PostgreSQL Execution)]
      Kafka[(Kafka)]
      Redis[(Redis)]
      ObjectStore[(Object Storage)]
      VectorDB[(Vector Store)]
    end

    APIGW --> BFF
    APIGW --> WorkflowSvc
    APIGW --> RegistrySvc
    APIGW --> ApprovalSvc
    APIGW --> AnalyticsSvc

    WorkflowSvc --> PgMeta
    RegistrySvc --> PgMeta
    PolicySvc --> PgMeta
    AuditSvc --> PgMeta

    WorkflowSvc --> ExecOrch
    ExecOrch --> TaskDispatcher
    TaskDispatcher --> WorkerPool
    WorkerPool --> ConnectorRouter

    ExecOrch --> PgExec
    TaskDispatcher --> Kafka
    WorkerPool --> Kafka
    ApprovalSvc --> PgExec

    ExecOrch --> Redis
    SchedulerSvc --> Kafka

    WorkerPool --> ObjectStore
    WorkerPool --> VectorDB
```

## 6. Runtime Architecture
Execution runtime is designed as a distributed state machine:
- Execution Orchestrator owns workflow-level state transitions
- Task Dispatcher materializes runnable step tasks
- Worker Pool executes step types in isolated workers
- Approval Service handles human wait states and escalations
- Scheduler Service handles time-based triggers and delayed retries

State writes are durable before publication of downstream tasks (write then publish pattern).

## 7. Service Communication Model
Communication modes:
- Synchronous: API Gateway to control-plane services for CRUD and query operations
- Asynchronous: Kafka events for execution lifecycle and decoupled analytics/audit pipelines
- Internal RPC: gRPC or HTTP for low-latency service-to-service commands requiring immediate response

Reliability patterns:
- Outbox pattern for event publication
- Idempotency keys for command APIs
- Consumer deduplication for at-least-once delivery

## 8. Deployment Architecture
Target deployment model:
- Kubernetes-based deployment
- Separate node pools for control plane and execution plane
- Horizontal pod autoscaling by service-specific metrics
- Blue-green or canary rollout support

```mermaid
flowchart TB
    subgraph Region A
      LB[Ingress and Load Balancer]
      K8s[Kubernetes Cluster]
      CPNS[Control Namespace]
      EPNS[Execution Namespace]
      DATA[Managed Data Services]
    end

    subgraph Region B DR
      DRK8s[Standby Kubernetes Cluster]
      DRDATA[Replicated Data Services]
    end

    LB --> K8s
    K8s --> CPNS
    K8s --> EPNS
    CPNS --> DATA
    EPNS --> DATA
    DATA --> DRDATA
```

## 9. Multi-Tenancy and Isolation
Isolation levels:
- Identity isolation: tenant-scoped claims in access tokens
- Authorization isolation: workspace and project role scopes
- Data isolation: tenant_id as mandatory partition key plus row-level access policy
- Queue isolation: topic partitioning and execution keying by tenant
- Compute isolation: execution worker pools with tenant-aware quotas

Optional hardened mode:
- Dedicated runtime worker pools per tenant for strict separation

## 10. Availability and DR Strategy
- Control-plane availability target: 99.9 percent
- Execution durability target: RPO <= 5 minutes
- Multi-AZ deployment for all critical services
- Point-in-time recovery for relational stores
- Kafka replication factor set to tolerate broker failure
- Runbook-driven failover to secondary region for severe outages

## 11. Request Lifecycle
```mermaid
sequenceDiagram
    participant Client
    participant APIGW as API Gateway
    participant WF as Workflow Service
    participant Policy as Policy Service
    participant Exec as Execution Orchestrator
    participant DB as Metadata and Execution DB
    participant Bus as Kafka

    Client->>APIGW: Start workflow request
    APIGW->>WF: Validate payload and permissions
    WF->>Policy: Evaluate start policy
    Policy-->>WF: Allow
    WF->>Exec: Create execution command
    Exec->>DB: Persist execution created
    Exec->>Bus: Publish execution.created
    Exec-->>WF: Execution accepted
    WF-->>Client: Execution id and status
```

## 12. Workflow Lifecycle
```mermaid
stateDiagram-v2
    [*] --> Draft
    Draft --> Validated
    Validated --> Published
    Published --> PromotedStaging
    PromotedStaging --> PromotedProduction
    Published --> Deprecated
    Deprecated --> Archived
```

## 13. Approval Lifecycle
```mermaid
stateDiagram-v2
    [*] --> Pending
    Pending --> Approved
    Pending --> Rejected
    Pending --> Escalated
    Escalated --> Approved
    Escalated --> Rejected
    Approved --> [*]
    Rejected --> [*]
```

## 14. Architectural Weaknesses and Mitigations
- Weakness: Complex event choreography can increase debugging difficulty
  - Mitigation: strict event contracts, correlation id propagation, replay tooling
- Weakness: Multi-tenant noisy neighbor effects in shared worker pools
  - Mitigation: quota-based scheduling and optional dedicated worker pools
- Weakness: Policy latency can affect request experience
  - Mitigation: policy decision caching with short TTL and invalidation events

## 15. Scalability Path
Phase 1:
- Shared worker pools, tenant-aware quotas, single region active

Phase 2:
- Tenant tiering, dedicated pools for premium regulated tenants, cross-region active-passive

Phase 3:
- Federated control-plane shards and regional execution planes for data residency

## 16. Capacity Envelopes and Guardrails
To align with future-scale review scenarios, this architecture defines explicit envelopes:
- Baseline envelope (Version 1 target): 10,000 executions per day, 500 concurrent active executions per tenant
- Growth envelope (post-Version 1): 1,000 concurrent executions platform-wide sustained
- Enterprise envelope (future): millions of executions daily via horizontal partitioning and regional execution planes

Guardrails:
- Queue lag SLOs drive worker autoscaling and intake throttling
- Tenant fairness controls prevent starvation from noisy-neighbor tenants
- Control-plane write operations use admission control when execution-plane degradation is detected

## 17. Service Topology for Version 1
To avoid premature microservice sprawl, Version 1 implementation starts with logical service boundaries but deploys selected domains together:
- Combined deployment unit A: workflow service plus registry service
- Combined deployment unit B: approval service plus notification service
- Combined deployment unit C: analytics ingestion plus audit sink adapters

Decomposition to independently deployed services remains a planned evolution path once traffic and team scale justify operational overhead.
