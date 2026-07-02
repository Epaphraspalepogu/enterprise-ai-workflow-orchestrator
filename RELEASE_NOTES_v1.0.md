# Release Notes v1.0.0

Release date: 2026-07-02

## Highlights
- Platform is feature complete across orchestration, runtime, registry, API, UI, and cloud infrastructure layers.
- Open-source readiness package added (community files, governance, templates, docs, examples).
- Production readiness artifacts added for security, observability, benchmarking, and resilience validation.

## Included Areas
- Foundation and domain layers
- Workflow definition and execution engine
- Agent, tool, prompt, knowledge-memory runtimes
- Registry and distributed execution platforms
- Enterprise API platform and AI Studio
- Docker, Kubernetes, Helm, Terraform deployment assets

## Compatibility Matrix
- Java: 21+
- Maven: 3.9+
- Node.js: 22+
- Kubernetes: 1.29+
- Helm: 3.14+
- Terraform: 1.7+

## Known Limitations
- Requires external CLIs for full local infra validation.
- Full backend reactor build may fail until core-domain version mismatch is resolved.

## Upgrade and Migration Notes
- Initial GA release; migration guidance applies to pre-1.0 internal adopters.
- Validate Helm values and environment contracts before production rollout.
- Review security and deployment checklists prior to cutover.

## Support Matrix
- Community support for v1.x in this repository.
- Security fixes prioritized for active stable line.
