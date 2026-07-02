# Release Guide

## Target
Open-source release v1.0.0.

## Release Checklist
1. Run CI, security, infra validation, and benchmark suites.
2. Confirm docs and examples are synchronized with architecture contracts.
3. Generate SBOM and sign release artifacts.
4. Verify changelog and release notes.
5. Validate rollback path.
6. Publish GitHub release and announce support policy.

## Packaging
- Source archive
- Container image manifests
- Helm chart package
- SBOM and signatures
- Release notes and known limitations

## Post-Release
- Monitor issue intake and critical regressions.
- Publish patch plan for v1.0.1 if needed.
