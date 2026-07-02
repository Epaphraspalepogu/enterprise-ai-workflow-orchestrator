# Resume Screening

## Architecture Diagram
```mermaid
flowchart LR
  A[Resume Input] --> B[Parse CV]
  B --> C[Score Candidate]
  C --> D[Policy Check]
  D --> E[Write Shortlist]
```

## Execution Flow
1. Parse resume into normalized profile fields.
2. Score relevance against role criteria.
3. Enforce fairness and policy checks.
4. Write candidate status to ATS.

## Expected Outputs
- Candidate score and rationale
- Policy decision record
- ATS shortlist update result
