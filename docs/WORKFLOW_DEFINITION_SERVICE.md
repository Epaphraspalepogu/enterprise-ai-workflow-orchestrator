# Workflow Definition Service

## Purpose
Define the application-layer architecture for workflow definition management.

This module owns workflow definitions and lifecycle management only.

Module location:
- platform/workflow-definition-service

Out of scope:
- execution runtime
- scheduling
- AI runtime behavior
- persistence implementation
- transport APIs

## Application Layer Boundaries
The service follows application-layer orchestration with strict domain reuse.

Contains:
- use cases
- commands
- queries
- DTOs
- ports
- mappers
- validators
- policies
- application events

Does not contain:
- repository implementation
- database clients
- message broker clients
- web controllers

## Use Cases
Lifecycle:
- Create Workflow
- Update Workflow Metadata
- Delete Workflow
- Duplicate Workflow
- Archive Workflow
- Enable Workflow
- Disable Workflow

Version management:
- Create Draft
- Publish Version
- Rollback Version
- Compare Versions
- Clone Version
- List Versions

Structure management:
- Add/Remove/Update/Move/Configure Node
- Add/Remove/Update Edge
- Create/Update/Delete Variable

Tag and catalog:
- Add/Remove/Search Tags
- Search Workflows

Validation:
- Detailed validation report generation

Import/Export:
- JSON
- YAML
- format abstraction for future Git synchronization

Templates:
- Save as template
- Instantiate from template
- Category/favorite/sharing metadata

## Ports and Adapters Model
Defined ports:
- WorkflowRepository
- WorkflowVersionRepository
- TemplateRepository
- SearchRepository
- AuditRepository
- EventPublisher
- Clock
- IdentityProvider
- AuthorizationService
- WorkflowDefinitionCodec

Ports are interfaces only.
No adapter implementation exists in this phase.

## Validation Pipeline
Pipeline class:
- WorkflowValidationPipeline

Validation outputs:
- ValidationReportDto
- ValidationIssue
- ValidationIssueType

Checks include:
- missing start node
- missing end node
- duplicate ids
- disconnected nodes
- cycles
- invalid expressions
- broken references
- schema validation
- variable validation
- configuration validation

## Authorization Model
Permission enum:
- READ
- WRITE
- PUBLISH
- DELETE
- ARCHIVE
- ADMIN
- WORKSPACE_OWNERSHIP

Authorization integration:
- every use case checks permission through AuthorizationService
- actor identity sourced from IdentityProvider

## Audit and Events
State-changing use cases emit:
- audit entry through AuditRepository
- application event through EventPublisher

Events include:
- workflow.created
- workflow.updated
- workflow.published
- workflow.archived
- workflow.deleted
- workflow.template.created
- workflow.version.created
- workflow.version.published
- workflow.version.rolledback

## Sequence Diagram
```mermaid
sequenceDiagram
    participant Client
    participant App as WorkflowDefinitionApplicationService
    participant Auth as AuthorizationService
    participant Repo as WorkflowRepository
    participant Audit as AuditRepository
    participant Events as EventPublisher

    Client->>App: publishVersion(command)
    App->>Auth: hasPermission(actor, workspace, PUBLISH)
    Auth-->>App: allowed
    App->>Repo: findById(workflowId)
    Repo-->>App: WorkflowAggregate
    App->>App: invoke domain publish(version)
    App->>Repo: save(workflow)
    App->>Audit: append(auditEntry)
    App->>Events: publish(workflow.version.published)
    App-->>Client: VersionDetailsDto
```

## Lifecycle Diagram
```mermaid
stateDiagram-v2
    [*] --> DRAFT
    DRAFT --> PUBLISHED: publishVersion
    PUBLISHED --> DISABLED: disableWorkflow
    DISABLED --> PUBLISHED: enableWorkflow
    PUBLISHED --> ARCHIVED: archiveWorkflow
    DISABLED --> ARCHIVED: archiveWorkflow
    ARCHIVED --> [*]
```

## Layer Diagram
```mermaid
flowchart LR
    C[Commands/Queries] --> S[Application Service]
    S --> D[Core Domain Aggregates]
    S --> P[Ports]
    P --> A[Adapters in future phase]
```

## Future Extension Points
- adapter implementations for database and event transport
- REST/gRPC API module on top of use case interfaces
- richer version diff semantics
- template collaboration controls
- Git-based import/export adapters via WorkflowDefinitionCodec
