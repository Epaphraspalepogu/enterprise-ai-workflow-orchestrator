# Security Alert Investigation

## Architecture Diagram
```mermaid
flowchart LR
  A[Security Alert] --> B[Enrichment]
  B --> C[SecOps Analysis]
  C --> D[Policy Decision]
  D --> E[Escalation]
```

## Execution Flow
1. Receive alert event from SIEM.
2. Enrich with asset and identity context.
3. Analyze severity and likely attack chain.
4. Enforce policy for containment and escalation.
5. Create incident and notify responders.

## Expected Outputs
- Alert enrichment payload
- Severity and confidence classification
- Escalation ticket reference
