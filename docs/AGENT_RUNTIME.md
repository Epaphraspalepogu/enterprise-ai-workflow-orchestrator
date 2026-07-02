# Agent Runtime Framework

## 1. Purpose
The Agent Runtime Framework is the execution-time AI runtime that powers Agent nodes inside the Workflow Execution Engine.

It is not an agent registry.
It is not a provider adapter module.
It is a modular runtime orchestration layer with strict contracts and extension points.

Location:
- platform/agent-runtime

## 2. Scope
Included:
- agent runtime domain model
- lifecycle state machine and transition validation
- reusable execution pipeline
- policy composition framework
- model routing abstraction contracts
- prompt resolution abstraction contracts
- memory abstraction contracts
- tool runtime contracts (interfaces only)
- guardrail contracts
- observability contracts
- Workflow Execution Engine integration via AgentNodeExecutor

Excluded:
- provider integrations (OpenAI, Azure OpenAI, Anthropic, Gemini, local engines)
- vector database integration
- tool implementations
- persistence adapters
- REST APIs

## 3. Package Layout
- domain.model: agent definition, context, session, input/output, statistics, execution result, capabilities, policies, variables
- domain.lifecycle: agent lifecycle state machine and lifecycle manager
- application.pipeline: modular pipeline stage contracts and default pipeline
- runtime: default stage implementations and runtime service
- policy: composable policy contracts and engine
- modelrouting: model provider/router/request/response/policy abstractions
- prompt: resolver/template/renderer/version/optimizer/validator abstractions
- memory: memory provider/query/result/update contracts
- tool: tool executor/resolver/request/response/context/policy/capability contracts
- guardrail: input/output/content safety abstractions
- observability: token/cost/latency/model/memory/prompt/tool/tracing telemetry interfaces
- execution: execution-engine mapping, events, agent node executor, registration helper

## 4. Runtime Domain Model
Core runtime entities include:
- AgentDefinition
- AgentContext
- AgentSession
- AgentConfiguration
- AgentMetadata
- AgentInput
- AgentOutput
- AgentState
- AgentLifecycleTransition
- AgentStatistics
- AgentExecutionResult
- AgentCapabilities
- AgentPolicySet
- AgentVariable

## 5. Agent Lifecycle
States:
- CREATED
- INITIALIZED
- READY
- RUNNING
- WAITING
- TOOL_CALL
- MEMORY_LOOKUP
- MODEL_INFERENCE
- VALIDATION
- COMPLETED
- FAILED
- RETRYING
- CANCELLED

Transitions are validated by AgentStateMachine.
Invalid transitions are rejected with explicit errors.

```mermaid
stateDiagram-v2
    [*] --> CREATED
    CREATED --> INITIALIZED
    CREATED --> CANCELLED
    INITIALIZED --> READY
    INITIALIZED --> FAILED
    INITIALIZED --> CANCELLED
    READY --> RUNNING
    READY --> CANCELLED
    RUNNING --> WAITING
    RUNNING --> TOOL_CALL
    RUNNING --> MEMORY_LOOKUP
    RUNNING --> MODEL_INFERENCE
    RUNNING --> VALIDATION
    RUNNING --> RETRYING
    RUNNING --> COMPLETED
    RUNNING --> FAILED
    RUNNING --> CANCELLED
    WAITING --> RUNNING
    WAITING --> CANCELLED
    TOOL_CALL --> RUNNING
    TOOL_CALL --> FAILED
    TOOL_CALL --> RETRYING
    MEMORY_LOOKUP --> RUNNING
    MEMORY_LOOKUP --> FAILED
    MEMORY_LOOKUP --> RETRYING
    MODEL_INFERENCE --> VALIDATION
    MODEL_INFERENCE --> FAILED
    MODEL_INFERENCE --> RETRYING
    VALIDATION --> COMPLETED
    VALIDATION --> FAILED
    VALIDATION --> RETRYING
    RETRYING --> RUNNING
    RETRYING --> FAILED
    RETRYING --> CANCELLED
    FAILED --> RETRYING
    FAILED --> CANCELLED
```

## 6. Execution Pipeline
Pipeline stages:
1. Input
2. Policy Evaluation
3. Context Enrichment
4. Memory Retrieval
5. Prompt Resolution
6. Tool Planning
7. Model Selection
8. LLM Execution Interface
9. Output Validation
10. Memory Update
11. Execution Result

Default pipeline implementation:
- DefaultAgentExecutionPipeline

```mermaid
flowchart TD
    A[AgentInput] --> B[PolicyEvaluationStage]
    B --> C[ContextEnrichmentStage]
    C --> D[MemoryRetrievalStage]
    D --> E[PromptResolutionStage]
    E --> F[ToolPlanningStage]
    F --> G[ModelSelectionStage]
    G --> H[LlmExecutionStage]
    H --> I[OutputValidationStage]
    I --> J[MemoryUpdateStage]
    J --> K[AgentExecutionResult]
```

## 7. Model Routing
Abstractions:
- ModelProvider
- ModelRouter
- ModelCapabilities
- ModelSelectionPolicy
- ModelRequest
- ModelResponse
- ModelConfiguration
- ModelMetadata
- ModelSelection

Default router:
- DefaultModelRouter
- FirstMatchSelectionPolicy

No provider integration is implemented in this phase.

## 8. Prompt Runtime
Abstractions:
- PromptResolver
- PromptTemplate
- PromptVariables
- PromptRenderer
- PromptVersionResolver
- PromptOptimizer
- PromptValidator
- ResolvedPrompt

Default stage:
- DefaultPromptResolutionStage

## 9. Memory Runtime
Abstractions:
- MemoryProvider
- MemoryQuery
- MemoryResult
- MemoryUpdate
- MemoryType:
  - CONVERSATION
  - WORKFLOW
  - SEMANTIC
  - WORKING
  - LONG_TERM
  - CHECKPOINT

No storage implementation is included.

## 10. Tool Runtime Contracts
Interfaces only:
- ToolExecutor
- ToolResolver
- ToolRequest
- ToolResponse
- ToolContext
- ToolPolicy
- ToolCapability
- ToolPlan

No tool adapter or connector implementation is included.

## 11. Policy Framework
Composable policy model:
- AgentPolicy
- PolicyContext
- PolicyDecision
- CompositePolicyEngine

Policy categories defined as extension contracts:
- CostPolicy
- LatencyPolicy
- RetryPolicy
- SecurityPolicy
- ModelPolicy
- MemoryPolicy
- OutputPolicy
- ApprovalPolicy

## 12. Guardrails
Abstractions:
- InputValidation
- OutputValidation
- ContentFilter
- PiiDetection
- HallucinationDetection
- ConfidenceScore
- SafetyRule

No AI moderation or classification implementation is included.

## 13. Observability
Telemetry contracts:
- RuntimeTelemetry
- TokenUsageTelemetry
- CostTelemetry
- LatencyTelemetry
- ModelUsageTelemetry
- MemoryUsageTelemetry
- PromptUsageTelemetry
- ToolUsageTelemetry
- ExecutionMetricsTelemetry
- RuntimeTracing

## 14. Workflow Execution Engine Integration
Integration points:
- AgentNodeExecutor
- ExecutionContextMapper
- NodeResultMapper
- AgentRuntimeEventPublisher
- ExecutorRegistration

Integration model:
- execution engine resolves NodeExecutor by capability
- AgentNodeExecutor supports only AGENT node types
- execution context is mapped to AgentContext
- AgentExecutionResult is mapped to NodeExecutionResult

No switch-based dispatch is introduced in execution engine.

```mermaid
sequenceDiagram
    participant Engine as WorkflowExecutionEngine
    participant Registry as NodeExecutorRegistry
    participant AgentExec as AgentNodeExecutor
    participant Runtime as AgentRuntime
    participant Pipeline as DefaultAgentExecutionPipeline

    Engine->>Registry: resolve(node)
    Registry-->>Engine: AgentNodeExecutor
    Engine->>AgentExec: execute(node, executionContext)
    AgentExec->>Runtime: execute(agentDefinition, agentContext, agentInput)
    Runtime->>Pipeline: execute(...)
    Pipeline-->>Runtime: AgentExecutionResult
    Runtime-->>AgentExec: AgentExecutionResult
    AgentExec-->>Engine: NodeExecutionResult
```

## 15. Class Diagram
```mermaid
classDiagram
    class AgentRuntime {
      <<interface>>
      +execute(definition, context, input)
    }
    class DefaultAgentRuntime
    class AgentExecutionPipeline {
      <<interface>>
      +execute(definition, context, input)
    }
    class DefaultAgentExecutionPipeline
    class AgentNodeExecutor
    class ModelRouter {
      <<interface>>
    }
    class MemoryProvider {
      <<interface>>
    }
    class PromptResolver {
      <<interface>>
    }

    AgentRuntime <|.. DefaultAgentRuntime
    AgentExecutionPipeline <|.. DefaultAgentExecutionPipeline
    DefaultAgentRuntime --> AgentExecutionPipeline
    AgentNodeExecutor --> AgentRuntime
    DefaultAgentExecutionPipeline --> ModelRouter
    DefaultAgentExecutionPipeline --> MemoryProvider
    DefaultAgentExecutionPipeline --> PromptResolver
```

## 16. Testing Coverage
Current tests validate:
- lifecycle valid and invalid transitions
- policy composition and denial behavior
- model routing selection and response routing
- prompt resolution stage behavior
- memory retrieval/update contract usage
- pipeline stage ordering and result generation
- guardrail output validation behavior
- execution engine integration via AgentNodeExecutor

## 17. Future Provider Integration
Future model providers can be added behind ModelProvider without changing:
- AgentNodeExecutor
- AgentExecutionPipeline contract
- execution engine orchestration flow

Planned future provider modules:
- Azure OpenAI provider adapter
- OpenAI provider adapter
- Anthropic provider adapter
- Gemini provider adapter
- Local inference provider adapter
