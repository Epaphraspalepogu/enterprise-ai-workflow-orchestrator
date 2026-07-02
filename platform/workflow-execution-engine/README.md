# Workflow Execution Engine Module

This module contains deterministic workflow orchestration primitives for the platform application layer.

## Current Capabilities
- lifecycle state machine with guarded transitions
- immutable execution context and statistics
- workflow graph builder and traversal planner
- pluggable node executor registry and execution pipeline
- retry and timeout policy frameworks
- checkpoint abstraction contract and no-op implementation
- execution event model with observer/listener contracts
- baseline unit test suite

## Out of Scope
- infrastructure adapters
- distributed runtime coordination
- API endpoints
- external connector execution adapters
