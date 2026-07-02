# Document Approval

## Architecture Diagram
```mermaid
flowchart LR
  A[Document Submission] --> B[Classify]
  B --> C[Policy Check]
  C --> D[Approval Task]
  D --> E[Notify]
```

## Execution Flow
1. Classify document type and sensitivity.
2. Evaluate policy controls.
3. Route to approvers by role.
4. Send approval outcome notifications.

## Expected Outputs
- Classification result
- Approval chain and timestamps
- Notification status
