# Platform Foundation Modules

This directory contains shared, business-agnostic infrastructure modules used by all future services.

## Modules
- `core-domain`: business aggregates, value objects, domain events, and domain rules.
- `workflow-definition-service`: application-layer workflow definition management (use cases, commands, queries, DTOs, ports, validators, mappers).
- `workflow-execution-engine`: application-domain execution orchestration primitives including lifecycle state machine, graph traversal, pluggable executors, retry/timeout policies, and execution events.
- `distributed-execution`: distributed orchestration contracts for coordinator/dispatcher/scheduler/worker frameworks, provider-independent messaging, checkpointing/recovery/state management, load balancing, fault tolerance, telemetry, and registry-driven discovery.
- `agent-runtime`: modular agent execution runtime that plugs into the workflow execution engine with lifecycle management, policy/pipeline orchestration, model routing contracts, prompt/memory abstractions, and guardrail interfaces.
- `tool-runtime`: provider-agnostic tool execution runtime with lifecycle management, provider/discovery contracts, execution pipeline, security/policy abstractions, request/response framework, and integrations for agent-runtime and workflow-execution-engine.
- `knowledge-memory-runtime`: provider-agnostic runtime for conversational, workflow, semantic, and long-term memory plus enterprise knowledge retrieval, context assembly, ranking/chunking, embedding/vector contracts, and execution/agent integrations.
- `prompt-runtime`: provider-independent runtime and registry contracts for prompt assets, rendering, composition, versioning, governance, validation, evaluation, optimization, and prompt node execution.
- `registry-platform`: control-plane registry architecture with generic and asset-specific registries, discovery/search/versioning/dependency abstractions, governance/security contracts, registry events, observability telemetry interfaces, and runtime integration resolvers.
- `common`: shared primitives and utility contracts.
- `config`: validated application configuration and feature flag contracts.
- `telemetry`: structured logging and metrics interfaces.
- `errors`: exception hierarchy and error mapping.
- `domain-base`: abstract domain entity and aggregate foundations.
- `shared-interfaces`: reusable generic interfaces and extension contracts.
- `events`: canonical event envelope contracts and publish/subscribe interfaces.
- `security-abstractions`: authn/authz and tenant-scope abstractions.
- `persistence`: repository and persistence behavior contracts.
- `api-foundation`: standard response wrappers and global exception handling.
- `testing-kit`: base test classes and reusable test doubles.

## Rules
- No business entities, business workflows, or endpoint implementations.
- No direct dependencies between future service modules.
- Keep modules contract-first and independently testable.

Exception:
- `core-domain` intentionally contains business entities and domain rules, while still remaining infrastructure-free.
