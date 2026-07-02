# Registry Platform

## 1. Purpose
The Registry Platform is the Control Plane catalog for reusable AI assets across the orchestration platform.

It provides provider-independent contracts for:
- registry hierarchy and lifecycle
- discovery and dependency resolution
- search abstractions
- governance and security controls
- event model and observability
- runtime integration interfaces

This phase intentionally excludes:
- persistence adapters
- database implementations
- REST APIs
- caching implementations
- broker integrations

## 2. Architecture
The module is implemented at [platform/registry-platform](../platform/registry-platform) and follows Clean Architecture.

Logical layers:
- Domain: generic registry model, lifecycle, versioning, dependencies, metadata
- Registry: asset-type registry contracts
- Discovery: generic discovery and resolution contracts
- Search: full-text, metadata, capability, tag, category, dependency, semantic contracts
- Governance and Security: ownership, review, approval, publishing, audit, access-control contracts
- Events and Observability: canonical registry events and telemetry contracts
- Integration: runtime-facing resolver interfaces

```mermaid
flowchart LR
    Domain[Domain Contracts]
    Registries[Asset Registries]
    Discovery[Discovery Framework]
    Search[Search Framework]
    Governance[Governance and Security]
    Events[Event Model]
    Observability[Telemetry Contracts]
    Integrations[Runtime Integration Interfaces]

    Domain --> Registries
    Domain --> Discovery
    Domain --> Search
    Domain --> Governance
    Domain --> Events
    Domain --> Observability
    Registries --> Integrations
    Discovery --> Integrations
    Search --> Integrations
```

## 3. Registry Hierarchy
Generic registry abstractions:
- `Registry`
- `RegistryEntry`
- `RegistryMetadata`
- `RegistryVersion`
- `RegistryState`
- `RegistryStatistics`
- `RegistryCategory`
- `RegistryTags`
- `RegistryPermissions`
- `RegistryOwner`
- `RegistryDependency`
- `RegistryReference`
- `RegistrySearchRequest`
- `RegistrySearchResult`
- `RegistryFilter`
- `RegistrySort`
- `RegistrySnapshot`

Specialized registries:
- Agent Registry: register, update, deprecate, publish, clone, fork, search, compare, rollback, dependency graph, capability discovery
- Tool Registry: metadata, capabilities, provider support, security metadata, versioning, discovery, compatibility
- Prompt Registry: template catalog, versioning, publishing, approvals, dependencies, prompt libraries
- Workflow Registry: template catalog, publishing, versioning, import/export, dependencies, validation
- Knowledge Registry: collections, documents, indexes, embeddings, retrieval metadata, policies
- Model Registry: llm metadata, embedding metadata, capabilities, context limits, cost/latency metadata, availability, provider compatibility
- Plugin Registry: installation, lifecycle, compatibility, dependencies, marketplace metadata, extension discovery
- Policy Registry: security, cost, memory, prompt, runtime, organization, workspace policies

```mermaid
classDiagram
    class Registry~T~
    class AgentRegistry
    class ToolRegistry
    class PromptRegistry
    class WorkflowRegistry
    class KnowledgeRegistry
    class ModelRegistry
    class PluginRegistry
    class PolicyRegistry

    Registry <|-- AgentRegistry
    Registry <|-- ToolRegistry
    Registry <|-- WorkflowRegistry
    Registry <|-- KnowledgeRegistry
    Registry <|-- ModelRegistry
    Registry <|-- PluginRegistry
    Registry <|-- PolicyRegistry
```

## 4. Discovery Framework
Core discovery contracts:
- `RegistryDiscoveryService`
- `CapabilityResolver`
- `DependencyResolver`
- `CompatibilityChecker`
- `VersionResolver`
- `AssetLocator`
- `ReferenceResolver`

These contracts are generic and can be implemented for any asset category without coupling to runtime providers.

## 5. Search Architecture
Search contracts:
- `FullTextSearch`
- `MetadataSearch`
- `CapabilitySearch`
- `TagSearch`
- `CategorySearch`
- `DependencySearch`
- `SemanticSearch`

No search engine implementations are included in this phase.

## 6. Dependency Graph
Dependency contracts:
- `DependencyGraphService`
- `DependencyGraph`
- `DependencyNode`

These support transitive dependency traversal, dependent lookup, and cycle detection.

## 7. Governance Model
Governance contracts:
- ownership: `OwnershipService`
- review workflow: `ReviewWorkflowService`
- approvals: `ApprovalService`
- publishing and deprecation: `PublishingService`, `DeprecationService`
- audit: `AuditService`
- access control: `AccessControlService`
- organization/workspace policy evaluation: `OrganizationPolicyService`, `WorkspacePolicyService`

Security contracts:
- `RegistrySecurityContext`
- `RegistryPermissionEvaluator`
- `PolicyAttachmentService`

## 8. Event Model
Canonical registry events:
- `AssetRegistered`
- `AssetUpdated`
- `AssetPublished`
- `AssetDeprecated`
- `AssetArchived`
- `AssetDeleted`
- `AssetVersionCreated`
- `AssetDiscovered`
- `DependencyAdded`
- `DependencyRemoved`
- `PolicyAttached`
- `PolicyDetached`

```mermaid
sequenceDiagram
    participant Runtime
    participant Discovery as RegistryDiscoveryService
    participant Registry
    participant EventBus as Event Publisher

    Runtime->>Discovery: discover(request)
    Discovery->>Registry: resolve/search/version/dependencies
    Registry-->>Discovery: registry references
    Discovery-->>Runtime: discovery result
    Registry->>EventBus: AssetDiscovered
```

## 9. Observability
Telemetry contracts:
- `RegistryUsageTelemetry`
- `SearchLatencyTelemetry`
- `AssetPopularityTelemetry`
- `DependencyGraphTelemetry`
- `VersionAdoptionTelemetry`
- `RegistryGrowthTelemetry`
- `LookupLatencyTelemetry`
- `CacheHitRatioTelemetry`

## 10. Runtime Integrations
Registry-facing interfaces were added for:
- Agent Runtime: `AgentRuntimeAssetResolver`
- Tool Runtime: `ToolRuntimeAssetResolver`
- Prompt Runtime: `PromptRuntimeAssetResolver`
- Knowledge Runtime: `KnowledgeRuntimeAssetResolver`
- Workflow Definition Service: `WorkflowDefinitionAssetResolver`
- Execution Engine: `ExecutionEngineAssetResolver`

Adapter contracts added in runtime modules:
- [platform/agent-runtime/src/main/java/com/orchestrator/platform/agentruntime/integration/registry/RegistryBackedPromptResolver.java](../platform/agent-runtime/src/main/java/com/orchestrator/platform/agentruntime/integration/registry/RegistryBackedPromptResolver.java)
- [platform/agent-runtime/src/main/java/com/orchestrator/platform/agentruntime/integration/registry/RegistryBackedPromptVersionResolver.java](../platform/agent-runtime/src/main/java/com/orchestrator/platform/agentruntime/integration/registry/RegistryBackedPromptVersionResolver.java)
- [platform/agent-runtime/src/main/java/com/orchestrator/platform/agentruntime/integration/registry/RegistryBackedToolResolver.java](../platform/agent-runtime/src/main/java/com/orchestrator/platform/agentruntime/integration/registry/RegistryBackedToolResolver.java)
- [platform/tool-runtime/src/main/java/com/orchestrator/platform/toolruntime/integration/registry/RegistryBackedToolDiscoveryService.java](../platform/tool-runtime/src/main/java/com/orchestrator/platform/toolruntime/integration/registry/RegistryBackedToolDiscoveryService.java)
- [platform/knowledge-memory-runtime/src/main/java/com/orchestrator/platform/knowledgememoryruntime/integration/registry/RegistryAwareKnowledgeProvider.java](../platform/knowledge-memory-runtime/src/main/java/com/orchestrator/platform/knowledgememoryruntime/integration/registry/RegistryAwareKnowledgeProvider.java)

## 11. Extension Points
Implementers can extend the registry platform by providing:
- registry implementations per asset category
- discovery and compatibility strategies
- pluggable search backends
- governance policy engines
- access-control and approval workflows
- telemetry exporters and metric backends
- event publishers/subscribers

## 12. Testing Scope
Contract-level tests were added to cover:
- registration and versioning flows
- discovery and search contracts
- dependency and compatibility contracts
- governance and permissions contracts
- event model integrity
- registry hierarchy and runtime integration interfaces
- runtime adapter integration tests in agent, tool, and knowledge-memory modules
