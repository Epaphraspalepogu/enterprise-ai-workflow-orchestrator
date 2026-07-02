# Code Review Assistant

## Architecture Diagram
```mermaid
flowchart LR
  A[PR Event] --> B[Load Diff]
  B --> C[Static + LLM Analysis]
  C --> D[Policy Gate]
  D --> E[Post Review Comments]
```

## Execution Flow
1. Trigger on pull request opened event.
2. Retrieve changed files and metadata.
3. Generate review findings and severity.
4. Apply policy checks (for example, secret leakage).
5. Publish comments to SCM system.

## Expected Outputs
- Review findings list
- Severity summary
- Posted comment references
