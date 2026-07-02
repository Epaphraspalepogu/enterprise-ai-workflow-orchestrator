# SDK Design

## 1. Purpose
Define official SDK contracts and developer workflows for building Agents and Tools.

## 2. SDK Design Goals
- stable contracts over implementation details
- minimal boilerplate with convention-based defaults
- strong typing and schema validation
- explicit lifecycle and version controls
- clear packaging and distribution path

## 3. SDK Portfolio
| SDK | Primary Use |
|---|---|
| Agent SDK | Build, test, package, and publish Agent extensions |
| Tool SDK | Build, test, package, and publish Tool connectors |
| Policy SDK | Optional extension of policy evaluation providers |
| Common DX Utilities | Shared metadata validators, packaging and diagnostics |

## 4. Agent SDK

### 4.1 Agent Lifecycle
- Draft
- Validated
- Approved
- Published
- Deprecated
- Archived

Lifecycle rules:
- only approved and published versions are eligible for restricted environments
- deprecation must include replacement and timeline metadata

### 4.2 Required Agent Interfaces
Core contracts:
- AgentDefinition: declares identity, version, metadata, contracts
- AgentHandler: executes agent logic for a request context
- AgentValidator: validates configuration and contract compliance
- AgentPackagingDescriptor: declares package manifest and compatibility

Optional contracts:
- AgentPreProcessorHook
- AgentPostProcessorHook
- AgentEvaluationHook

### 4.3 Agent Metadata Contract
Required:
- agent id
- version
- owner
- domain tags
- input contract ref
- output contract ref
- risk class
- model policy ref
- allowed tool scopes

Optional:
- latency and cost profile hints
- compliance labels
- migration target metadata

### 4.4 Agent Configuration Model
Configuration tiers:
- compile-time defaults in package manifest
- environment overrides via platform configuration
- workflow-level overrides within policy boundaries

### 4.5 Prompt Registration Integration
Workflow:
1. register prompt artifact version
2. link prompt ref in agent manifest
3. run prompt compatibility check
4. publish agent only if prompt policy gates pass

### 4.6 Memory Access Integration
Agent SDK exposes:
- scoped read requests
- scoped write requests
- context budget hints
- provenance-aware retrieval metadata

Constraints:
- direct memory backend calls are not allowed
- all memory access must pass policy and scope guards

### 4.7 Tool Access Integration
Agent tool calls go through platform tool runtime client.

Agent SDK responsibilities:
- tool entitlement declaration
- typed request and response contracts
- retry safety hints
- policy denial handling conventions

### 4.8 Event Hooks
Agent hooks for:
- pre-execution
- post-execution
- tool invocation started and completed
- fallback activated
- contract violation detected

### 4.9 Validation Model
Validation layers:
- metadata completeness
- contract consistency
- policy compatibility
- prompt reference validity
- packaging compatibility

### 4.10 Versioning Model
- semantic versioning required
- minor versions for additive changes
- major versions for breaking interface or contract changes
- deprecation notices required before removal

### 4.11 Packaging and Distribution
Agent package includes:
- manifest
- contract references
- compatibility matrix
- changelog
- signature and provenance metadata

Distribution path:
- local package -> internal registry draft -> approval -> publish -> environment promotion

### 4.12 Agent Developer Workflow
1. initialize agent extension project
2. define metadata and contracts
3. bind prompt and tool scopes
4. run local validation and tests
5. package and sign
6. register draft
7. pass review gates
8. publish and monitor

## 5. Tool SDK

### 5.1 Tool SDK Scope
Supports building connectors for:
- REST APIs
- Databases
- Kafka
- Slack
- Jira
- GitHub
- Splunk
- Azure AI Search
- MCP servers
- internal enterprise systems

### 5.2 Required Tool Interfaces
Core contracts:
- ToolDefinition
- ToolHandler
- ToolValidator
- ToolPackagingDescriptor

Optional contracts:
- ToolHealthCheckProvider
- ToolRateLimitAdvisor
- ToolCircuitBreakerHints

### 5.3 Registration Model
Tool registration includes:
- capability manifest
- auth mode declaration
- secret reference schema
- input and output contracts
- retry and idempotency profile

### 5.4 Authentication and Configuration
Supported auth patterns:
- API key reference
- OAuth client credentials reference
- signed request configuration
- enterprise token broker integration

Configuration scopes:
- global defaults
- workspace and project overrides
- environment-specific endpoints and credentials

### 5.5 Error Handling Contract
Error categories:
- validation
- authentication
- authorization
- dependency failure
- timeout
- rate limit
- non-retryable provider error

Tool responses must map provider-specific errors to platform error taxonomy.

### 5.6 Retry and Resilience Hints
Tool SDK exposes declarative hints for:
- retryable vs non-retryable failures
- backoff recommendation
- idempotency support
- circuit breaker thresholds

### 5.7 Testing Requirements
Minimum test suites:
- contract tests
- integration tests with mocked provider
- resilience tests for retry and timeout behavior
- security tests for secret handling and scope enforcement

### 5.8 Packaging and Distribution
Same governed lifecycle as Agent SDK:
- package and sign
- register draft
- validate and approve
- publish and promote

### 5.9 Tool Developer Workflow
1. initialize connector template
2. define capability and auth model
3. define contracts and resilience profile
4. run local and integration tests
5. package and sign
6. submit to registry and complete approvals
7. configure environment scopes
8. monitor runtime health

## 6. SDK Versioning Strategy
### 6.1 Semantic Versioning
- major: breaking interface or contract changes
- minor: additive non-breaking capabilities
- patch: fixes and non-functional improvements

### 6.2 Compatibility Guarantees
- SDK major version guarantees compatibility with declared platform major range
- plugin manifest must declare tested SDK and platform ranges

### 6.3 Deprecation Policy
- deprecations announced in minor release notes
- deprecation window duration defined by platform policy
- removal only in next major after documented migration path

### 6.4 Breaking Change Process
1. publish design note and rationale
2. provide migration guide and compatibility matrix
3. support dual compatibility period where feasible
4. remove deprecated surface in next major

## 7. Migration Guides
Every SDK release with compatibility impact must include:
- changed interfaces
- behavioral changes
- migration steps
- known edge cases
- rollback recommendations

## 8. Documentation Requirements
Every public SDK surface requires:
- reference docs
- lifecycle and metadata examples
- testing checklist
- version compatibility statement
- troubleshooting section

## 9. Success Criteria for SDK Quality
- new developer can publish first valid extension within one day
- zero undocumented public interfaces
- compatibility checks catch regressions before merge
- migration guidance available before any breaking release
