# Changelog

All notable changes to this project are documented in this file.

## [1.0.0] - 2026-07-02
### Added
- Production-ready cloud infrastructure artifacts across Docker, Kubernetes, Helm, and Terraform.
- Full AI Studio implementation integrated with enterprise API contracts.
- Observability, logging, tracing, security, and resilience configuration artifacts.
- Open-source release packaging files, templates, examples, and operational documentation.
- Benchmark, resilience validation, threat model, and release documentation.

### Changed
- Normalized Helm chart templates and values schema for consistency.
- Expanded developer and operations guidance for v1.0 release readiness.

### Known Limitations
- Some local validations depend on external CLIs (helm, terraform, kustomize) being installed.
- Backend full-reactor build may be impacted by existing core-domain type mismatch until patched.
