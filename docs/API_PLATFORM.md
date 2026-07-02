# API Platform Architecture

## 1. Purpose
Define the enterprise API surface for workflow orchestration consumers across REST, GraphQL, and WebSocket protocols using contract-first and provider-independent interfaces.

## 2. Design Goals
- Unified external API for workflows, execution, registry, runtime, and administration.
- Stable contracts with explicit versioning and deprecation policies.
- Security abstractions for authentication and authorization without provider lock-in.
- Cross-cutting consistency for pagination, filtering, projection, validation, and errors.
- SDK and OpenAPI contract generation support as first-class abstractions.

## 3. Module Scope
Implemented module:
- platform/api-platform

Implemented layers:
- Controller contracts (REST endpoints by capability)
- Service contracts (domain-oriented API service boundaries)
- Integration gateways (runtime service ports)
- Security contracts (authn/authz)
- Versioning contracts
- Validation and mapping contracts
- Pagination/filter/projection contracts
- Error contracts
- GraphQL contracts (query/mutation/subscription models)
- WebSocket contracts (channel/message/publisher)
- OpenAPI and SDK generation contracts

Runtime composition in RC1:
- Executable server module: `applications/orchestration-server`
- API controllers wired with concrete service implementations for all capability groups
- Seeded demo data available at startup
- OpenAPI UI served at `/swagger-ui/index.html`
- Health probes served at `/actuator/health`, `/actuator/health/liveness`, `/actuator/health/readiness`

## 4. Package Layout
- com.orchestrator.platform.apiplatform.controller
- com.orchestrator.platform.apiplatform.service
- com.orchestrator.platform.apiplatform.integration
- com.orchestrator.platform.apiplatform.security.authentication
- com.orchestrator.platform.apiplatform.security.authorization
- com.orchestrator.platform.apiplatform.versioning
- com.orchestrator.platform.apiplatform.validation
- com.orchestrator.platform.apiplatform.mapping
- com.orchestrator.platform.apiplatform.pagination
- com.orchestrator.platform.apiplatform.error
- com.orchestrator.platform.apiplatform.graphql
- com.orchestrator.platform.apiplatform.websocket
- com.orchestrator.platform.apiplatform.openapi
- com.orchestrator.platform.apiplatform.sdk
- com.orchestrator.platform.apiplatform.dto

## 5. REST API Capability Groups
- Workflow API
- Agent API
- Prompt API
- Tool API
- Knowledge API
- Registry API
- Execution API
- Scheduler API
- Monitoring API
- Administration API
- Contract export API (OpenAPI/Swagger/SDK)

## 6. Security Model (Contract Level)
- Authentication methods modeled as enum: JWT, OAuth2, OIDC, API key, session token, service account.
- Authentication contract produces normalized identity context.
- Authorization contract evaluates RBAC permission + ABAC context.
- Tenant scoping modeled through organization/workspace/project fields in identity and authorization context.

## 7. Versioning and Compatibility
- Versioning strategies:
  - URI versioning
  - Header versioning
  - Media type versioning
- Deprecation policy captures deprecated and sunset timestamps and migration guidance.
- Compatibility checker abstraction allows policy evolution independent of transport.

## 8. GraphQL and WebSocket Support
- GraphQL query/mutation/subscription contracts defined independently of GraphQL server vendor.
- WebSocket channels standardized for execution/workflow/agent/tool/registry/metrics/log/progress streams.
- WebSocket publisher and API service contracts separate transport from event production.

## 9. OpenAPI and SDK Contracts
- OpenApiContractProvider defines OpenAPI and Swagger contract publishing.
- SdkGenerationContract defines supported language targets and generation contract output.
- SDK factory/client abstractions cover Java, Python, TypeScript, Go, and .NET.

## 10. Integration Boundaries
The module depends on existing platform services through gateway interfaces only:
- WorkflowDefinitionGateway
- ExecutionEngineGateway
- DistributedExecutionGateway
- RegistryGateway
- KnowledgeGateway
- PromptGateway
- ToolGateway
- AgentGateway

## 11. Runtime Flow
```mermaid
flowchart LR
    Client[External Client] --> REST[REST Controllers]
    Client --> GQL[GraphQL Controller]
    Client --> WS[WebSocket Controller]
    REST --> Service[API Service Contracts]
    GQL --> Service
    WS --> Service
    Service --> Sec[AuthN/AuthZ Contracts]
    Service --> Val[Validation Contracts]
    Service --> Gateways[Integration Gateways]
    Gateways --> WF[Workflow Definition Service]
    Gateways --> EXE[Workflow Execution Engine]
    Gateways --> DEX[Distributed Execution]
    Gateways --> REG[Registry Platform]
    Gateways --> AG[Agent Runtime]
    Gateways --> TL[Tool Runtime]
    Gateways --> PR[Prompt Runtime]
    Gateways --> KM[Knowledge Memory Runtime]
```

## 12. Contract Layering
```mermaid
flowchart TB
    C[Controllers] --> S[Service Interfaces]
    S --> X[Cross-Cutting Contracts]
    X --> Sec[Security]
    X --> Ver[Versioning]
    X --> Err[Error]
    X --> Pg[Pagination/Filtering/Projection]
    X --> V[Validation]
    S --> I[Integration Gateways]
    I --> Runtimes[Platform Runtime Modules]
```

## 13. Testing Strategy Implemented
- Controller contract behavior tests
- Security contract tests
- Versioning and deprecation tests
- GraphQL and WebSocket contract tests
- Pagination/filtering/projection tests
- Error model tests
- Integration gateway contract tests
- OpenAPI and SDK contract tests
- Validation layer tests

## 14. RC1 Notes
- Concrete service implementations and runtime wiring are available for local/demo execution.
- GraphQL and WebSocket service contracts are wired with demo implementations for end-to-end API validation.
- Authentication remains placeholder-only for RC1 demo mode.