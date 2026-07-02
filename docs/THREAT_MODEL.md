# Threat Model

## System Context
The platform orchestrates workflow execution, AI runtime calls, tool invocations, and knowledge retrieval across multi-tenant boundaries.

## Trust Boundaries
1. External user and system clients to API gateway.
2. Control plane to execution plane.
3. Runtime services to external connectors.
4. Platform services to data stores and secret managers.

## Key Assets
- Workflow definitions and execution state
- Tenant-scoped data and knowledge artifacts
- Secrets and credentials
- Policy decisions and audit trails
- Model and token usage records

## Threats and Mitigations
| Threat | Primary Mitigation |
|---|---|
| Unauthorized data access | tenant scoping, RBAC/ABAC, policy checks |
| Secret leakage | secret references, no plaintext secrets, scanner gates |
| Prompt injection | guarded prompts, retrieval filters, tool gating |
| Supply-chain compromise | SBOM, signing, dependency scanning |
| Lateral movement in cluster | network policies and namespace isolation |
| Replay/duplicate side effects | idempotency and checkpoint recovery controls |

## Abuse Cases
- Malicious prompt attempts tool misuse.
- Cross-tenant query attempts via crafted workflow input.
- Compromised connector token exfiltration.

## Security Controls
- Admission policies (OPA baseline)
- Structured audit events
- Security-focused alerting and incident runbooks
- Progressive rollout with rollback capability
