# Tool Runtime Framework

## 1. Purpose
The Tool Runtime Framework executes external capabilities on behalf of agents and workflow tool nodes while remaining provider-agnostic and architecture-safe.

This module does not implement concrete integrations.
It defines the runtime contracts, execution pipeline, provider model, policies, security abstractions, and integration seams for future provider adapters.

Location:
- platform/tool-runtime

## 2. Scope
Included:
- tool runtime domain model
- lifecycle state machine and transition enforcement
- reusable execution pipeline
- provider framework and provider registry contracts
- request and response abstraction framework
- security abstractions
- composable policy framework
- validation and transformation contracts
- observability interfaces
- execution engine integration via ToolNodeExecutor
- agent runtime integration bridges through interfaces
- exception hierarchy

Excluded:
- REST clients
- Slack, GitHub, Jira, Kafka, SQL, NoSQL, Splunk, Azure AI Search, MCP implementations
- persistence adapters
- REST APIs

## 3. Package Layout
- domain.model: tool definition, metadata, capabilities, config, request/response, execution result, session, schema, statistics, state
- domain.lifecycle: lifecycle state machine and manager
- runtime: runtime service and default stage implementations
- providers: provider abstractions, metadata, capabilities, registry, factory
- execution: execution-engine mapping, events, node executor, registration
- discovery: discovery contracts
- pipeline: replaceable pipeline stage contracts and default pipeline
- policy: composable policy model
- security: credential, authn, authz, token, secret abstractions
- validation: parameter, request, response validation and transformation contracts
- registry: registry-facing contracts
- observability: telemetry contracts
- message: request/response payload model for json, binary, streams, files, async, pagination
- integration.agent: bridges from tool runtime into agent runtime tool interfaces
- error: tool runtime exception hierarchy

## 4. Tool Runtime Domain Model
Core entities:
- ToolDefinition
- ToolMetadata
- ToolCapabilities
- ToolConfiguration
- ToolRequest
- ToolResponse
- ToolExecutionContext
- ToolExecutionResult
- ToolSession
- ToolStatistics
- ToolState
- ToolLifecycleTransition
- ToolParameter
- ToolParameters
- ToolSchema

## 5. Tool Lifecycle
States:
- CREATED
- INITIALIZED
- READY
- EXECUTING
- WAITING
- RETRYING
- FAILED
- CANCELLED
- COMPLETED

Lifecycle transitions are validated by ToolStateMachine.
Invalid transitions fail fast.

```mermaid
stateDiagram-v2
    [*] --> CREATED
    CREATED --> INITIALIZED
    CREATED --> CANCELLED
    INITIALIZED --> READY
    INITIALIZED --> FAILED
    INITIALIZED --> CANCELLED
    READY --> EXECUTING
    READY --> CANCELLED
    EXECUTING --> WAITING
    EXECUTING --> RETRYING
    EXECUTING --> COMPLETED
    EXECUTING --> FAILED
    EXECUTING --> CANCELLED
    WAITING --> EXECUTING
    WAITING --> CANCELLED
    RETRYING --> EXECUTING
    RETRYING --> FAILED
    RETRYING --> CANCELLED
    FAILED --> RETRYING
    FAILED --> CANCELLED
```

## 6. Execution Pipeline
Pipeline stages:
1. Request
2. Authorization
3. Policy Evaluation
4. Parameter Validation
5. Request Transformation
6. Provider Resolution
7. Tool Execution
8. Response Validation
9. Response Transformation
10. Telemetry
11. Result

Default implementation:
- DefaultToolExecutionPipeline

Every stage is independently replaceable.

```mermaid
flowchart TD
    A[ToolRequest] --> B[AuthorizationStage]
    B --> C[PolicyEvaluationStage]
    C --> D[ParameterValidationStage]
    D --> E[RequestTransformationStage]
    E --> F[ProviderResolutionStage]
    F --> G[ToolExecutionStage]
    G --> H[ResponseValidationStage]
    H --> I[ResponseTransformationStage]
    I --> J[TelemetryStage]
    J --> K[ToolExecutionResult]
```

## 7. Provider Framework
Abstractions:
- ToolProvider
- ToolProviderFactory
- ToolProviderRegistry
- ProviderCapabilities
- ProviderMetadata
- ProviderConfiguration

Designed for future provider classes:
- REST
- GraphQL
- SQL
- NoSQL
- Kafka
- File System
- Email
- Slack
- Jira
- GitHub
- Splunk
- Azure AI Search
- MCP
- Custom Providers

No provider implementation is included in this phase.

## 8. Request / Response Framework
Request payload abstractions:
- JsonRequestPayload
- BinaryRequestPayload
- StreamRequestPayload
- FileUploadRequestPayload

Response payload abstractions:
- JsonResponsePayload
- BinaryResponsePayload
- StreamResponsePayload
- AsyncResponsePayload
- PaginatedResponsePayload
- FileDownloadResponsePayload
- Pagination

This design supports:
- JSON
- Binary
- Streaming
- File Upload
- File Download
- Async Response
- Pagination

## 9. Security Model
Abstractions:
- Credentials
- ApiKeyCredentials
- OAuthCredentials
- SecretReferenceCredentials
- TokenProvider
- AuthenticationContext
- AuthorizationContext
- AuthorizationService
- SecretResolver

Security responsibilities remain abstract.
No concrete authn/authz implementation is included.

## 10. Policy Framework
Composable policy engine:
- ToolPolicy
- ToolPolicyContext
- PolicyDecision
- CompositeToolPolicyEngine

Policy categories:
- RetryPolicy
- TimeoutPolicy
- RateLimitPolicy
- CostPolicy
- SecurityPolicy
- CircuitBreakerPolicy
- CachingPolicy

## 11. Validation and Transformation
Contracts:
- ParameterValidator
- RequestTransformer
- ResponseValidator
- ResponseTransformer

These allow protocol-specific normalization without coupling the runtime to any provider.

## 12. Observability
Telemetry contracts:
- ExecutionTimeTelemetry
- SuccessRateTelemetry
- FailureRateTelemetry
- RetryTelemetry
- ProviderUsageTelemetry
- LatencyTelemetry
- CostTelemetry
- ThroughputTelemetry
- ErrorTelemetry
- ToolRuntimeTelemetry

No concrete monitoring adapter is included.

## 13. Agent Runtime Integration
The integration is interface-based only.

Bridges:
- AgentToolDiscoveryBridge
- AgentToolExecutorBridge

Capabilities exposed to agent runtime:
- discover tools
- select tools
- execute tools
- receive normalized results

No hard-coded dependency into agent internals is introduced.

## 14. Workflow Execution Engine Integration
Integration points:
- ToolNodeExecutor
- ExecutionContextMapper
- NodeResultMapper
- ToolRuntimeEventPublisher
- ExecutorRegistration

The workflow execution engine continues to use executor discovery.
No switch-based engine logic is added.

```mermaid
sequenceDiagram
    participant Engine as WorkflowExecutionEngine
    participant Registry as NodeExecutorRegistry
    participant ToolExec as ToolNodeExecutor
    participant Runtime as ToolRuntime
    participant Pipeline as DefaultToolExecutionPipeline
    participant Provider as ToolProvider

    Engine->>Registry: resolve(node)
    Registry-->>Engine: ToolNodeExecutor
    Engine->>ToolExec: execute(node, executionContext)
    ToolExec->>Runtime: execute(toolRequest)
    Runtime->>Pipeline: execute(toolRequest)
    Pipeline->>Provider: execute(toolRequest)
    Provider-->>Pipeline: ToolResponse
    Pipeline-->>Runtime: ToolExecutionResult
    Runtime-->>ToolExec: ToolExecutionResult
    ToolExec-->>Engine: NodeExecutionResult
```

## 15. Error Handling
Exception hierarchy includes:
- ToolRuntimeException
- ProviderFailureException
- ValidationFailureException
- TimeoutFailureException
- AuthorizationFailureException
- ConnectivityFailureException
- RateLimitException
- UnsupportedCapabilityException
- SerializationFailureException

## 16. Class Diagram
```mermaid
classDiagram
    class ToolRuntime {
      <<interface>>
      +execute(request)
    }
    class DefaultToolRuntime
    class ToolExecutionPipeline {
      <<interface>>
      +execute(request)
    }
    class DefaultToolExecutionPipeline
    class ToolProvider {
      <<interface>>
      +execute(request)
    }
    class ToolProviderRegistry
    class ToolNodeExecutor
    class AgentToolExecutorBridge

    ToolRuntime <|.. DefaultToolRuntime
    ToolExecutionPipeline <|.. DefaultToolExecutionPipeline
    DefaultToolRuntime --> ToolExecutionPipeline
    DefaultToolExecutionPipeline --> ToolProviderRegistry
    ToolNodeExecutor --> ToolRuntime
    AgentToolExecutorBridge --> ToolRuntime
```

## 17. Testing Coverage
Current tests validate:
- lifecycle valid and invalid transitions
- provider resolution
- policy evaluation and denial behavior
- parameter validation and request/response transformation
- execution pipeline sequencing
- runtime delegation
- execution-engine integration
- agent-runtime integration bridges

## 18. Future Provider Integration
Future provider adapter modules can implement ToolProvider and be added without changing:
- ToolRuntime
- DefaultToolExecutionPipeline contracts
- ToolNodeExecutor
- Agent runtime tool bridge interfaces

Examples of future modules:
- tool-provider-rest
- tool-provider-github
- tool-provider-jira
- tool-provider-kafka
- tool-provider-splunk
- tool-provider-azure-search
- tool-provider-mcp
