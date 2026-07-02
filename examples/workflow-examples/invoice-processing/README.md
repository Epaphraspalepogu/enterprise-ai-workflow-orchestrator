# Invoice Processing

## Architecture Diagram
```mermaid
flowchart LR
  A[Invoice Source] --> B[Extract Fields]
  B --> C[Validate Rules]
  C --> D{Large Amount?}
  D -- Yes --> E[Human Approval]
  D -- No --> F[Auto Post]
  E --> F
```

## Execution Flow
1. Ingest invoice file.
2. Extract structured fields.
3. Validate tax, totals, and vendor data.
4. Route high-value invoices to approval.
5. Post approved invoice to ERP.

## Expected Outputs
- Validated invoice payload
- Approval decision metadata
- ERP posting reference ID
