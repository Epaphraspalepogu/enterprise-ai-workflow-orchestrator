# Knowledge Assistant

## Architecture Diagram
```mermaid
flowchart LR
  A[User Query] --> B[Retrieve Context]
  B --> C[Grounded Compose]
  C --> D[Policy Gate]
  D --> E[Answer]
```

## Execution Flow
1. Receive user question.
2. Retrieve relevant knowledge snippets.
3. Compose grounded answer with citations.
4. Enforce response policy checks.
5. Return final response.

## Expected Outputs
- Answer text
- Citation list
- Policy decision metadata
