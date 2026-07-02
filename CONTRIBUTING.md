# Contributing

Thank you for improving the Enterprise AI Workflow Orchestration Platform.

## Prerequisites
- Java 21
- Maven 3.9+
- Node.js 22+
- Docker Desktop

## Development Workflow
1. Open an issue for non-trivial changes.
2. Align with architecture contracts in docs/.
3. Implement with tests and docs updates in the same PR.
4. Run local quality checks.
5. Submit PR using the provided template.

## Local Quality Checks
```bash
mvn -pl platform/api-platform -am -DskipTests package
cd web/ai-studio && npm ci && npm run lint && npm test && npm run build
```

## Pull Request Requirements
- Clear scope and motivation.
- Test evidence included.
- Backward compatibility impact documented.
- Security and operational impact documented.
- Documentation updated.

## Design and Architecture Rules
- Treat docs/ as architecture contracts.
- Do not introduce cross-module coupling that bypasses existing interfaces.
- Preserve provider-independence in infrastructure.
- Keep tenant-isolation invariants intact.

## Commit and Versioning
- Use clear, imperative commit messages.
- Use Semantic Versioning for public contracts and release notes.

## Code Review Guidelines
- Prioritize correctness, reliability, and security.
- Verify observability and rollback readiness for runtime changes.
- Require migration notes for behavior changes.

## Community
See CODE_OF_CONDUCT.md and SUPPORT.md.
