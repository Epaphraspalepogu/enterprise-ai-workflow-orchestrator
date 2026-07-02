# Architecture

This is the release-level architecture entry point.

## Canonical Architecture Contracts
- docs/SYSTEM_ARCHITECTURE.md
- docs/SERVICE_DESIGN.md
- docs/WORKFLOW_ENGINE.md
- docs/EXECUTION_ENGINE.md
- docs/API_DESIGN.md
- docs/CLOUD_PLATFORM.md

## Platform Layers
1. Foundation and domain contracts
2. Workflow design and execution control plane
3. AI runtime plane (agent/tool/prompt/knowledge)
4. Registry and distributed execution
5. API and AI Studio user plane
6. Cloud infrastructure and operational control plane

## Cross-Cutting Concerns
- Security and policy enforcement
- Observability and auditability
- Reliability and recovery
- Multi-tenancy isolation
- Cost governance

## Architectural Invariants
- No cross-service database coupling.
- Contract-first APIs and events.
- Tenant boundary enforcement in all mutable operations.
- Workflow and runtime extensibility through interfaces.
- Provider-independent deployment model.
