# Prompt Runtime & Prompt Registry

## 1. Purpose
The Prompt Runtime & Prompt Registry treat prompts as first-class governed assets. Prompts are managed similarly to source code with lifecycle, versioning, composition, validation, evaluation, optimization, publishing, and execution-time rendering.

Location:
- platform/prompt-runtime

## 2. Scope
Included:
- prompt domain model
- lifecycle validation
- rendering pipeline with replaceable stages
- template engine abstractions
- composition framework
- versioning and diff contracts
- validation framework
- evaluation framework
- optimization framework
- governance and publishing contracts
- policy engine
- observability interfaces
- agent runtime integration bridges
- execution engine prompt node integration

Excluded:
- LLM provider integrations
- persistence adapters
- REST APIs

## 3. Architecture
Package structure:
- domain.model: prompt runtime types
- lifecycle: lifecycle validation rules
- runtime: rendering pipeline and runtime orchestration
- rendering: template engine contracts
- composition: fragments, inheritance, chaining
- versioning: diff, history, merge, rollback
- validation: rendering and governance validation contracts
- evaluation: evaluator and evaluation suite framework
- optimization: optimization and estimation contracts
- governance: approval, review, publishing, ownership, audit contracts
- policies: composable policy engine
- observability: telemetry interfaces
- registry: prompt registry contracts
- integration.agent: bridges for agent runtime prompt interfaces
- execution: prompt node executor and mapping

## 4. Prompt Model
Implemented runtime models:
- PromptDefinition
- PromptTemplate
- PromptVersion
- PromptVariant
- PromptMetadata
- PromptVariables
- PromptContext
- PromptOutput
- PromptExecution
- PromptStatistics
- PromptTags
- PromptCategory

## 5. Prompt Lifecycle
States:
- DRAFT
- REVIEW
- APPROVED
- PUBLISHED
- DEPRECATED
- ARCHIVED

Supported operations:
- review
- approve
- publish
- deprecate
- archive
- rollback
- clone
- fork
- version comparison

Lifecycle validation is enforced by PromptLifecycleValidator.

```mermaid
stateDiagram-v2
    [*] --> DRAFT
    DRAFT --> REVIEW
    DRAFT --> CLONE
    DRAFT --> FORK
    REVIEW --> APPROVED
    REVIEW --> ROLLBACK
    APPROVED --> PUBLISHED
    APPROVED --> ROLLBACK
    PUBLISHED --> DEPRECATED
    PUBLISHED --> ROLLBACK
    DEPRECATED --> ARCHIVED
    DEPRECATED --> ROLLBACK
```

## 6. Rendering Pipeline
Stages:
1. Input
2. Variable Resolution
3. Template Composition
4. Conditional Blocks
5. Formatting
6. Validation
7. Optimization
8. Policy Evaluation
9. Rendered Prompt

Default implementation:
- DefaultRenderingPipeline

```mermaid
flowchart TD
    A[PromptDefinition + Variables + Context] --> B[VariableResolutionStage]
    B --> C[TemplateCompositionStage]
    C --> D[ConditionalBlocksStage]
    D --> E[FormattingStage]
    E --> F[ValidationStage]
    F --> G[OptimizationStage]
    G --> H[PolicyEvaluationStage]
    H --> I[PromptOutput]
```

Every stage is replaceable.

## 7. Template Engine
Abstractions:
- TemplateEngine
- TemplateRenderer
- VariableResolver
- TemplateCompiler
- TemplateValidator
- TemplateFormatter
- CompiledTemplate

Future template engines can be plugged in without changing the runtime.

## 8. Prompt Composition
Supported composition model:
- reusable prompt fragments
- nested prompts
- prompt inheritance
- shared system prompts
- organization prompts
- workspace prompts
- workflow prompts
- agent prompts
- prompt chaining

Key contracts:
- PromptFragment
- TemplateCompositionService
- PromptInheritanceResolver
- PromptChain

## 9. Versioning Framework
Contracts:
- PromptDiff
- PromptVersionHistory
- VersionComparisonService
- VersionMergeService
- RollbackService

Versioning is designed around semantic versioning using the shared platform Version value object.

## 10. Validation Framework
Contracts for:
- MissingVariablesValidator
- UnusedVariablesValidator
- InvalidPlaceholdersValidator
- CircularReferencesValidator
- TemplateSyntaxValidator
- PromptSizeValidator
- PolicyComplianceValidator
- SecurityCheckValidator

All extend PromptValidationRule.

## 11. Evaluation Framework
Contracts:
- PromptEvaluator
- EvaluationRequest
- EvaluationResult
- EvaluationMetric
- EvaluationDataset
- EvaluationScenario
- EvaluationSuite

No provider-backed evaluation is implemented in this phase.

## 12. Optimization Framework
Contracts:
- PromptOptimizer
- CompressionOptimizer
- CostEstimator
- TokenEstimator
- ComplexityAnalyzer
- PromptScorer

No AI or model-driven optimization is implemented.

## 13. Governance Model
Governance contracts:
- ApprovalRecord
- ReviewHistoryEntry
- Ownership
- PublishingRule
- AuditTrailEntry
- PromptGovernanceService

Governance supports:
- approval workflow
- ownership
- review history
- publishing rules
- audit trail

## 14. Policy Framework
Composable policy engine:
- RuntimePolicy
- PolicyContext
- PolicyDecision
- CompositePolicyEngine

## 15. Observability
Telemetry contracts:
- PromptUsageTelemetry
- RenderLatencyTelemetry
- RenderFailureTelemetry
- VariableResolutionTelemetry
- TemplateCacheTelemetry
- PromptVersionTelemetry
- EvaluationMetricsTelemetry
- OptimizationMetricsTelemetry
- TokenEstimationTelemetry

## 16. Agent Runtime Integration
Interface-only integration:
- AgentPromptResolverBridge
- AgentPromptVersionResolverBridge

Agents can:
- resolve prompts
- load versions
- resolve runtime references

The integration remains provider-independent and loosely coupled.

## 17. Execution Engine Integration
Execution-engine integration uses executor discovery.

Implemented components:
- PromptNodeExecutor
- ExecutionContextMapper
- NodeResultMapper
- ExecutorRegistration
- PromptRuntimeEventPublisher

```mermaid
sequenceDiagram
    participant Engine as WorkflowExecutionEngine
    participant Registry as NodeExecutorRegistry
    participant Executor as PromptNodeExecutor
    participant PromptRegistry as PromptRegistry
    participant Runtime as PromptRuntime
    participant Pipeline as DefaultRenderingPipeline

    Engine->>Registry: resolve(node)
    Registry-->>Engine: PromptNodeExecutor
    Engine->>Executor: execute(node, executionContext)
    Executor->>PromptRegistry: resolve(promptReference)
    PromptRegistry-->>Executor: PromptDefinition
    Executor->>Runtime: render(definition, variables, context)
    Runtime->>Pipeline: render(...)
    Pipeline-->>Runtime: PromptOutput
    Runtime-->>Executor: PromptOutput
    Executor-->>Engine: NodeExecutionResult
```

## 18. Class Diagram
```mermaid
classDiagram
    class PromptRuntime {
      <<interface>>
      +render(definition, variables, context)
    }
    class DefaultPromptRuntime
    class RenderingPipeline {
      <<interface>>
      +render(definition, variables, context)
    }
    class DefaultRenderingPipeline
    class PromptRegistry {
      <<interface>>
      +resolve(reference)
    }
    class PromptNodeExecutor

    PromptRuntime <|.. DefaultPromptRuntime
    RenderingPipeline <|.. DefaultRenderingPipeline
    DefaultPromptRuntime --> RenderingPipeline
    PromptNodeExecutor --> PromptRuntime
    PromptNodeExecutor --> PromptRegistry
```

## 19. Testing Coverage
Current tests cover:
- lifecycle validation
- rendering pipeline sequencing
- versioning and composition contracts
- validation behavior
- evaluation and optimization contracts
- governance rules
- agent integration bridges
- execution-engine integration

## 20. Future Extension Points
Planned future integrations:
- pluggable template engines
- registry-backed persistence adapters
- prompt governance workflow adapters
- automated evaluation backends
- richer diff and merge tooling
- enterprise prompt registry and marketplace integration
