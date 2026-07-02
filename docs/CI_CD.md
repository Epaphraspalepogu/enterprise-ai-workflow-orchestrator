# CI/CD

## Pipeline Set
- ci.yml: build, lint, test, package
- security.yml: vulnerability and dependency scanning
- docker.yml: container build matrix
- infra-validate.yml: Helm, Kustomize, Terraform validation
- release.yml: release artifact + SBOM publishing
- rollback.yml: manual rollback trigger contract

## Pipeline Flow
```mermaid
flowchart LR
  PR[Pull Request] --> CI[CI]
  PR --> IV[Infra Validate]
  PR --> SC[Security Checks]
  CI --> M{Merge Approved}
  IV --> M
  SC --> M
  M --> MB[Main Branch]
  MB --> DB[Docker Build]
  MB --> RL[Release on Tag]
```

## CI Quality Gates
- Frontend: lint, unit tests, production build.
- Backend: compile/package target modules.
- Infrastructure: Helm lint, Kustomize render, Terraform validate.
- Security: filesystem and dependency scans.

## Release Policy
- Semantic tags trigger release workflow.
- Release artifacts include SBOM.
- Image signing is mandatory before production promotion.

## Rollback Policy
- Rollback is operator-triggered via revision input.
- Rollback runbook requires post-rollback synthetic checks.

## Future Enhancements
- Progressive delivery orchestration with automated canary analysis.
- Environment promotion workflow (dev -> staging -> prod) with signed attestations.
- Policy checks for Terraform plans and Kubernetes admission contracts.
