# Workflow Engine Design

## 1. Purpose
Define the workflow language, lifecycle model, validation semantics, and runtime interpretation rules for enterprise AI workflows.

## 2. Design Goals
- Expressive enough for enterprise automation patterns
- Deterministic runtime behavior for auditable operations
- Safe evolution through strict versioning
- Human approval and policy integration as first-class constructs
- Reusability through templates and sub-workflows

## 3. Workflow Model
A workflow definition is an immutable versioned document containing:
- Metadata
- Input and output contracts
- Variable model
- Step graph
- Error handling policies
- Trigger bindings
- Approval and policy checkpoints

## 4. Supported Control Flow Constructs
- Sequential steps
- Parallel branches with join policies
- Conditional routing
- Loop with explicit max iterations and exit conditions
- Dynamic routing based on expression evaluation
- Nested sub-workflow invocation
- Reusable step groups through templates

## 5. Step Types
| Step Type | Description |
|---|---|
| agent | Executes an agent task with prompt, model policy, tool access constraints |
| tool | Calls a registered tool or connector |
| approval | Pauses flow until human decision |
| condition | Evaluates expression and routes execution |
| loop | Iterative execution over collection or condition |
| subworkflow | Executes a versioned reusable workflow |
| wait | Sleeps until timer or event |
| transform | Data mapping and expression-based transformations |
| policy_check | Explicit policy evaluation checkpoint |

## 6. Workflow Definition Schema
The workflow schema is versioned and backward compatible.

### 6.1 Top-Level Structure
- schemaVersion
- metadata
- interfaces
- variables
- triggers
- steps
- transitions
- policies
- retryPolicyDefaults
- timeoutPolicyDefaults
- compensation

### 6.2 JSON Schema Draft
```json
{
  "$schema": "https://json-schema.org/draft/2020-12/schema",
  "title": "WorkflowDefinition",
  "type": "object",
  "required": [
    "schemaVersion",
    "metadata",
    "interfaces",
    "steps",
    "transitions"
  ],
  "properties": {
    "schemaVersion": {
      "type": "string",
      "pattern": "^1\\.[0-9]+$"
    },
    "metadata": {
      "type": "object",
      "required": ["name", "version", "owner", "status"],
      "properties": {
        "name": {"type": "string", "minLength": 3},
        "version": {"type": "string"},
        "owner": {"type": "string"},
        "status": {
          "type": "string",
          "enum": ["draft", "validated", "published", "deprecated", "archived"]
        },
        "tags": {
          "type": "array",
          "items": {"type": "string"}
        }
      }
    },
    "interfaces": {
      "type": "object",
      "required": ["input", "output"],
      "properties": {
        "input": {"type": "object"},
        "output": {"type": "object"}
      }
    },
    "variables": {
      "type": "array",
      "items": {
        "type": "object",
        "required": ["name", "type"],
        "properties": {
          "name": {"type": "string"},
          "type": {"type": "string"},
          "default": {}
        }
      }
    },
    "triggers": {
      "type": "array",
      "items": {
        "type": "object",
        "required": ["type"],
        "properties": {
          "type": {
            "type": "string",
            "enum": ["api", "schedule", "webhook", "event"]
          },
          "config": {"type": "object"}
        }
      }
    },
    "steps": {
      "type": "array",
      "minItems": 1,
      "items": {
        "type": "object",
        "required": ["id", "type", "config"],
        "properties": {
          "id": {"type": "string"},
          "type": {
            "type": "string",
            "enum": ["agent", "tool", "approval", "condition", "loop", "subworkflow", "wait", "transform", "policy_check"]
          },
          "config": {"type": "object"},
          "retryPolicy": {"type": "object"},
          "timeoutPolicy": {"type": "object"},
          "onFailure": {"type": "object"}
        }
      }
    },
    "transitions": {
      "type": "array",
      "items": {
        "type": "object",
        "required": ["from", "to"],
        "properties": {
          "from": {"type": "string"},
          "to": {"type": "string"},
          "condition": {"type": "string"}
        }
      }
    },
    "policies": {
      "type": "array",
      "items": {
        "type": "object",
        "required": ["checkpoint", "policyRef"],
        "properties": {
          "checkpoint": {
            "type": "string",
            "enum": ["pre_execution", "pre_step", "post_step", "pre_approval", "promotion"]
          },
          "policyRef": {"type": "string"}
        }
      }
    }
  }
}
```

## 7. Expression Language
Requirements:
- Side-effect free expressions only
- Deterministic evaluation
- Strongly typed variable access
- No direct network or filesystem operations

Expression use cases:
- Branch routing
- Loop exit conditions
- Dynamic parameter selection
- Policy condition hints

## 8. Versioning and Rollback
- Workflow versions are immutable once published
- Promotion references exact version identifiers
- Rollback is promotion of a previously approved version
- Dependency constraints prevent rollback to incompatible component versions unless override policy allows it

## 9. Retry, Timeout, Compensation Model
- Defaults at workflow level, overrides at step level
- Retry policy attributes:
  - maxAttempts
  - backoff strategy
  - retryable error classes
- Timeout policy attributes:
  - step timeout
  - approval timeout
  - overall execution timeout
- Compensation model:
  - optional compensating step per side-effecting step
  - compensation chain execution order is reverse topological

## 10. Scheduling and Event Triggering
- Supported trigger modes: API, schedule, webhook, event
- Trigger definitions are decoupled from workflow body
- Trigger policies enforce authn/authz and tenant-level constraints

## 11. Lifecycle States
```mermaid
stateDiagram-v2
    [*] --> Draft
    Draft --> ValidationInProgress
    ValidationInProgress --> Validated
    ValidationInProgress --> ValidationFailed
    Validated --> Published
    Published --> Promoted
    Published --> Deprecated
    Deprecated --> Archived
```

## 12. Runtime Interpretation Rules
- The workflow graph must be acyclic except explicit loop constructs
- Parallel branches require explicit join behavior:
  - all_success
  - any_success
  - quorum
- Approval steps emit waiting state and suspend downstream step scheduling
- Subworkflow step inherits caller context only through explicit interface mapping
- Policy checkpoints are executed according to ordering rules before state transition commitment

## 13. Validation Layers
- Structural validation against workflow schema
- Semantic validation of graph consistency and references
- Policy validation for restricted constructs
- Dry-run validation for selected connectors and contracts

## 14. Weaknesses and Mitigations
- Weakness: Dynamic routing may reduce predictability
  - Mitigation: enforce expression constraints and runtime route audits
- Weakness: Nested workflows can increase debugging complexity
  - Mitigation: hierarchical tracing and subworkflow boundary visualization
- Weakness: Compensation paths can be incomplete
  - Mitigation: deployment guardrails for side-effecting steps without compensation metadata

## 15. Determinism and Safety Constraints
Mandatory constraints:
- Each workflow must define one explicit start step and at least one terminal step
- Step ids must be globally unique within workflow version
- Transition graph validation must reject unreachable steps
- Loop steps must declare hard maxIterations and maxDuration
- Dynamic route targets must be statically enumerable at validation time

Subworkflow constraints:
- Caller to callee mapping must be explicit and schema-validated
- Subworkflow recursion is prohibited in Version 1
- Maximum nested depth is configurable, default is 3

Join determinism:
- Parallel joins must define conflict resolution behavior for variable merges
- Missing merge behavior is validation-failing

## 16. Compatibility Guarantees
- Minor schema versions may add optional fields only
- Published workflow versions remain executable for the supported major lifecycle window
- Validation engine must be version-aware and deterministic across environments
