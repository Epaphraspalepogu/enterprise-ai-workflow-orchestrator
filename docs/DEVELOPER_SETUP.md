# Developer Setup Guide

## Prerequisites
- Java 21+
- Maven 3.9+
- Node.js 22+
- Docker Desktop

## Setup Steps
1. Clone repository.
2. Build backend modules from root.
3. Run executable backend server from `applications/orchestration-server`.
4. Install and run AI Studio from `web/ai-studio`.
5. Validate seeded demo workflow execution via `/api/v1/workflows/execute`.
6. Start Docker profile as needed.

## Commands
Backend build:
```bash
mvn clean install
```

Backend run:
```bash
mvn -pl applications/orchestration-server spring-boot:run
```

Frontend setup and run:
```bash
cd web/ai-studio
npm ci
npm test
npm run build
npm run dev
```

API and health verification:
```bash
GET http://localhost:8080/actuator/health
GET http://localhost:8080/api/v1/workflows
GET http://localhost:8080/swagger-ui/index.html
```

## Recommended Local Profiles
- Minimal: core API + UI + mock integrations
- Full: all platform and observability dependencies

## Verification
- Backend package command succeeds.
- Backend tests pass.
- Frontend test/build succeeds.
- Example workflow can be executed end-to-end.
