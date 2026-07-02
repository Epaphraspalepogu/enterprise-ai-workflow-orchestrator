# Hotel Content Validation

## Architecture Diagram
```mermaid
flowchart LR
  A[Hotel Content] --> B[Validation Prompt]
  B --> C[Compliance Agent]
  C --> D[Publish Decision]
```

## Execution Flow
1. Pull pending content items.
2. Validate factual and style constraints.
3. Score against brand and policy requirements.
4. Approve or reject publication.

## Expected Outputs
- Validation report
- Compliance score
- CMS publication decision
