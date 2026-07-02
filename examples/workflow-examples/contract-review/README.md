# Contract Review

## Architecture Diagram
```mermaid
flowchart LR
  A[Contract Doc] --> B[Extract Clauses]
  B --> C[Risk Scoring]
  C --> D[Legal Approval]
```

## Execution Flow
1. Fetch contract document.
2. Extract key legal clauses and obligations.
3. Score risk by policy profile.
4. Request legal approval for high-risk contracts.

## Expected Outputs
- Clause summary
- Risk score and flagged sections
- Approval decision with comments
