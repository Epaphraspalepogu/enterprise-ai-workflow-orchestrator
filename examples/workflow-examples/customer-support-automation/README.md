# Customer Support Automation

## Architecture Diagram
```mermaid
flowchart LR
  A[Ticket Event] --> B[Triage]
  B --> C[Retrieve KB]
  C --> D[Draft Response]
  D --> E[Send Reply]
```

## Execution Flow
1. Consume ticket creation event.
2. Classify intent and severity.
3. Retrieve relevant knowledge snippets.
4. Generate grounded draft response.
5. Send response through CRM connector.

## Expected Outputs
- Ticket classification
- Response draft with citations
- CRM delivery status
