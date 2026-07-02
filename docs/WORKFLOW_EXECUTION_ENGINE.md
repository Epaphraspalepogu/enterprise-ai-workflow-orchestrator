# Workflow Execution Engine

## 1. Purpose
The Workflow Execution Engine module provides deterministic execution orchestration for workflow versions. It translates immutable workflow definitions into runtime execution state transitions while preserving clean architectural boundaries and extension points.

This module is implementation-focused for orchestration primitives only:
- no transport layer or API adapters
- no infrastructure persistence adapters
- no connector-specific runtime integrations

## 2. Module Scope
Location: platform/workflow-execution-engine

### Included
- execution lifecycle state machine and transition guardrails
- workflow graph building and traversal planning
- pluggable node executor discovery and invocation pipeline
- execution context model and context management contracts
- retry policy framework and strategy abstractions
- timeout policy framework and decision manager
- checkpoint abstraction contracts
- execution events and observers/listeners
- unit tests for core orchestration behavior

### Excluded
- distributed orchestration coordination
- message broker integration
- durable checkpoint persistence adapters
- external scheduler integration
- API controllers and service endpoints

## 3. Package Overview
- state: lifecycle states, transition model, lifecycle manager
- context: immutable execution context, metadata, statistics, resolvers
- graph: workflow graph model, builder, traversal planner
- interpreter: node execution contracts, validators, enrichers, executor registry
- pipeline: interceptor, middleware, hook, and execution pipeline composition
- retry: retry policy, strategy, decision, coordinator, context/history
- timeout: timeout policy, decision model, timeout manager
- checkpoint: checkpoint contracts and no-op implementation
- event: engine lifecycle and node execution events
- observer: observer/listener contracts for state and event monitoring
- executor: default starter executors
- service: orchestration entry point and execution result
- policy: engine-level policy aggregate

## 4. Lifecycle State Model
Supported states:
- CREATED
- VALIDATING
- READY
- RUNNING
- WAITING
- PAUSED
- RETRYING
- FAILED
- CANCELLED
- TIMED_OUT
- COMPLETED
- COMPENSATING
- ROLLED_BACK

Transition validation is enforced by ExecutionStateMachine, preventing illegal transitions and keeping lifecycle behavior deterministic.

```mermaid
stateDiagram-v2
    [*] --> CREATED
    CREATED --> VALIDATING
    CREATED --> CANCELLED
    VALIDATING --> READY
    VALIDATING --> FAILED
    VALIDATING --> CANCELLED
    READY --> RUNNING
    READY --> CANCELLED
    RUNNING --> WAITING
    RUNNING --> PAUSED
    RUNNING --> RETRYING
    RUNNING --> FAILED
    RUNNING --> CANCELLED
    RUNNING --> TIMED_OUT
    RUNNING --> COMPLETED
    RUNNING --> COMPENSATING
    WAITING --> RUNNING
    WAITING --> CANCELLED
    WAITING --> TIMED_OUT
    PAUSED --> RUNNING
    PAUSED --> CANCELLED
    RETRYING --> RUNNING
    RETRYING --> FAILED
    RETRYING --> TIMED_OUT
    FAILED --> RETRYING
    FAILED --> COMPENSATING
    FAILED --> ROLLED_BACK
    COMPENSATING --> ROLLED_BACK
    COMPENSATING --> FAILED
```

## 5. Execution Pipeline and Extensibility
Node execution is fully pluggable.

Key contracts:
- NodeExecutor: capability-based support and execution
- NodeExecutionValidator: pre-execution validation hooks
- ExecutionContextEnricher: context mutation via immutable copies
- ExecutionInterceptor: before/after/onError interception
- ExecutionMiddleware: around-invocation composition
- ExecutionHook: lightweight before/after lifecycle callbacks

Executor resolution avoids hardcoded node-type routing in the orchestration service. The registry resolves executors by capability matching (supports(node)).

## 6. Retry and Timeout Frameworks
### Retry
- RetryPolicy: max attempts + initial delay + strategy type
- RetryStrategy implementations: exponential, linear, fixed, none
- RetryCoordinator: central decision engine producing RetryResult

### Timeout
- TimeoutPolicy: node, execution, and global timeout thresholds
- TimeoutManager: timeout decision derivation from execution clocks
- TimeoutDecision: continue or timeout category classification

## 7. Runtime Context Model
ExecutionContext is immutable and tracks:
- execution metadata (execution/workflow identifiers, version, correlation, trace, tenant, user, environment)
- variables and metadata values
- current node and visited path
- execution statistics (executed nodes, retries, failures, waits)
- timeline and history entries
- start timestamp

Context changes always return a new context instance.

## 8. Events and Observability Hooks
The module emits engine events, including:
- ExecutionStarted
- NodeStarted
- NodeCompleted
- NodeFailed
- ExecutionPaused
- ExecutionResumed
- ExecutionCancelled
- ExecutionCompleted
- ExecutionTimedOut
- ExecutionRetried
- CheckpointCreated

Observers can subscribe via ExecutionObserver, and state transitions can be monitored via ExecutionListener.

## 9. Execution Flow
```mermaid
sequenceDiagram
    participant C as Caller
    participant E as WorkflowExecutionEngine
    participant S as ExecutionStateMachine
    participant P as ExecutionPipeline
    participant X as NodeExecutor
    participant R as RetryCoordinator
    participant T as TimeoutManager

    C->>E: execute(version, metadata, variables, policy)
    E->>S: CREATED -> VALIDATING -> READY -> RUNNING
    loop per node
        E->>T: evaluate timeout
        T-->>E: continue/timeout decision
        E->>P: execute(node, context)
        P->>X: executor.execute(node, context)
        X-->>P: NodeExecutionResult
        P-->>E: result
        alt failure
            E->>R: evaluate retry
            R-->>E: retry/fail
        end
    end
    E->>S: RUNNING -> COMPLETED
```

## 10. Testing Coverage
Unit tests currently validate:
- legal and illegal state transitions
- retry decision behavior and max-attempt handling
- timeout decision behavior
- pipeline extension ordering
- end-to-end completion path through sample workflow graph

## 11. Future Evolution
Planned next steps:
- durable checkpoint repository port + adapter contracts
- distributed scheduler and partition-aware execution ownership
- richer condition evaluator with typed operators and validation diagnostics
- compensation and rollback execution plan strategies
- replay and deterministic recovery tooling
