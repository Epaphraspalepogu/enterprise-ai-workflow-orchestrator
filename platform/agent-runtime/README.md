# Agent Runtime Framework Module

This module contains the modular runtime contracts and orchestration needed to execute Agent nodes from the Workflow Execution Engine.

## Capabilities
- runtime domain model and lifecycle state machine
- reusable execution pipeline with stage interfaces
- composable policy engine contracts
- model routing abstractions and default router
- prompt and memory runtime abstractions
- tool runtime contracts (interfaces only)
- guardrail and observability interfaces
- execution engine integration via AgentNodeExecutor

## Out of Scope
- model provider integrations (OpenAI, Azure OpenAI, Anthropic, Gemini, local)
- persistence adapters
- vector store integrations
- REST APIs
- tool implementation adapters
