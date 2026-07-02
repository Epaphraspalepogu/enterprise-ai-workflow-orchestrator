# Enterprise AI Workflow Orchestration Platform

Open-source, enterprise-grade platform for designing, governing, and operating AI workflows across heterogeneous runtimes and infrastructure.

Version: v1.0.0-rc1

## What Is Included
- Core orchestration contracts and domain model
- Workflow definition and execution engine
- Agent, tool, prompt, and knowledge-memory runtimes
- Registry and distributed execution frameworks
- Enterprise API platform
- AI Studio web console
- Docker, Kubernetes, Helm, and Terraform deployment assets
- Security, observability, resilience, and operations documentation

## Repository Layout
- docs/
- platform/
- web/
- infrastructure/
- examples/
- sdk/
- scripts/
- .github/

## Quick Start
Prerequisites:
- Java 21+
- Maven 3.9+
- Node.js 22+
- Docker Desktop (optional for local non-container run)

Backend:
```bash
mvn clean install
mvn -pl applications/orchestration-server spring-boot:run
```

Frontend:
```bash
cd web/ai-studio
npm ci
npm test
npm run build
npm run dev
```

Docker:
```bash
docker compose up --build
```

Default local URLs:
- Backend API: http://localhost:8080/api/v1
- Swagger UI: http://localhost:8080/swagger-ui/index.html
- Health: http://localhost:8080/actuator/health
- Frontend (dev): http://localhost:5173

Seeded demo workflow:
- `wf-rc1-demo` (Start -> Prompt -> Agent -> Tool -> End)
- Execute via `POST /api/v1/workflows/execute`

## Documentation Entry Points
- docs/QUICK_START.md
- docs/ARCHITECTURE_OVERVIEW.md
- docs/DEVELOPER_GUIDE.md
- docs/DEPLOYMENT_GUIDE.md
- docs/CLOUD_PLATFORM.md
- docs/OBSERVABILITY.md
- docs/SECURITY.md
- docs/RELEASE_GUIDE.md
- docs/EXAMPLES.md

## Open Source Project Files
- CONTRIBUTING.md
- CODE_OF_CONDUCT.md
- SECURITY.md
- SUPPORT.md
- ROADMAP.md
- CHANGELOG.md
- LICENSE
- NOTICE
- RELEASE_NOTES_v1.0.md
- ARCHITECTURE.md

## Release Notes
See RELEASE_NOTES_v1.0.md and CHANGELOG.md.

## Known Limitations
- Docker validation requires Docker CLI/daemon to be installed and running on the local machine.
- Some infrastructure validation commands require external CLIs (helm, terraform, kustomize).