# Core Domain Model

## Purpose
Define the business-centric Domain-Driven Design model for the Enterprise AI Workflow Control Plane.

This module is implemented in:
- platform/core-domain

It contains business objects only:
- aggregates
- immutable value objects
- domain events
- domain validations

No service logic, repositories, controllers, or infrastructure adapters are included.

## Bounded Contexts
- Workflow Definition: workflow aggregate, versions, nodes, edges.
- Agent Registry: reusable agent aggregate.
- Tool Registry: enterprise tool aggregate.
- Prompt Management: prompt aggregate and approval state.
- Execution Domain: execution aggregate state and failure/checkpoint references.
- Governance Domain: approval, policy, environment promotion.
- Workspace Domain: workspace and project ownership boundaries.
- Extensibility Domain: plugin aggregate lifecycle.

## Aggregate Roots
- WorkflowAggregate
- AgentAggregate
- ToolAggregate
- PromptAggregate
- ExecutionAggregate
- ApprovalAggregate
- WorkspaceAggregate
- ProjectAggregate
- EnvironmentAggregate
- PluginAggregate
- PolicyAggregate

## Key Value Objects
Identifiers:
- WorkflowId
- ExecutionId
- AgentId
- ToolId
- PromptId
- WorkspaceId
- ProjectId
- NodeId
- UserId
- RoleId
- PermissionId

Domain-specific:
- Version
- TokenCost
- ModelIdentifier
- ExecutionStatus
- ApprovalStatus
- NodeType
- TriggerType
- RetryPolicy
- Timeout
- Expression
- JsonSchema
- SecretReference
- KnowledgeSourceReference
- PromptReference
- AgentReference
- ToolReference
- EnvironmentName

## Workflow Model
The workflow aggregate owns:
- identity and metadata
- trigger
- variables
- nodes
- edges
- tags
- ownership and audit metadata
- version collection and lifecycle

### Workflow Rules
- Exactly one Start node is required.
- Exactly one End node is required.
- Duplicate node IDs are forbidden.
- All edges must reference existing nodes.
- Cycles are only valid when traversing Loop nodes.
- Workflow versions are immutable objects.
- Only draft versions can be published.
- Published workflows can be enabled.

## Lifecycle Diagrams
```mermaid
stateDiagram-v2
    [*] --> DRAFT
    DRAFT --> PUBLISHED: publish
    PUBLISHED --> DISABLED: disable
    DISABLED --> PUBLISHED: enable
    PUBLISHED --> ARCHIVED: archive
    DISABLED --> ARCHIVED: archive
```

```mermaid
stateDiagram-v2
    [*] --> DRAFT
    DRAFT --> VALIDATED
    VALIDATED --> APPROVED
    APPROVED --> PUBLISHED
    PUBLISHED --> DEPRECATED
    DEPRECATED --> ARCHIVED
```

```mermaid
stateDiagram-v2
    [*] --> CREATED
    CREATED --> STARTED
    STARTED --> PAUSED
    PAUSED --> STARTED
    STARTED --> COMPLETED
    STARTED --> FAILED
    PAUSED --> FAILED
```

## Aggregate Relationships
```mermaid
erDiagram
    WORKSPACE ||--o{ PROJECT : contains
    PROJECT ||--o{ WORKFLOW : owns
    WORKFLOW ||--o{ WORKFLOW_VERSION : versions
    WORKFLOW ||--o{ WORKFLOW_NODE : contains
    WORKFLOW ||--o{ WORKFLOW_EDGE : transitions
    WORKFLOW_VERSION ||--o{ EXECUTION : executes
    EXECUTION ||--o{ APPROVAL : requests
    AGENT ||--o{ WORKFLOW_NODE : referenced_by
    TOOL ||--o{ WORKFLOW_NODE : referenced_by
    PROMPT ||--o{ AGENT : referenced_by
    POLICY ||--o{ WORKSPACE : applied_to
    PLUGIN ||--o{ WORKSPACE : installed_in
```

## Domain Events
The domain module emits business events only:
- workflow.created.v1
- workflow.published.v1
- workflow.archived.v1
- workflow.version.created.v1
- execution.started.v1
- execution.completed.v1
- execution.failed.v1
- approval.requested.v1
- approval.granted.v1
- approval.rejected.v1
- agent.registered.v1
- tool.registered.v1
- plugin.installed.v1
- policy.changed.v1
- workspace.created.v1
- project.created.v1
- prompt.published.v1

## Architectural Boundaries
- Domain model depends only on foundational contracts and domain base abstractions.
- No infrastructure frameworks are used in business behaviors.
- Domain events contain business facts only.
- Validation logic lives inside aggregate behavior and value object construction.

## Usage Guidance For Next Phase
Application services should:
- orchestrate use cases through these aggregates
- persist aggregate state via repository interfaces outside this module
- publish domain events via application layer translation
- keep all business invariant enforcement in this module
