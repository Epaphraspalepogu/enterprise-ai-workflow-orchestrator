# Quick Start

## Goal
Run the full RC1 platform locally with executable backend, AI Studio frontend, and a seeded end-to-end demo workflow.

## Prerequisites
- Java 21+
- Maven 3.9+
- Node.js 22+
- Docker Desktop (optional for local non-container run)

## Steps
1. Build backend reactor:
```bash
mvn clean install
```
2. Start backend server:
```bash
mvn -pl applications/orchestration-server spring-boot:run
```
3. Start AI Studio:
```bash
cd web/ai-studio
npm ci
npm run dev
```
4. Validate runtime endpoints:
```bash
# health
GET http://localhost:8080/actuator/health

# workflows
GET http://localhost:8080/api/v1/workflows
```
5. Execute seeded workflow:
```bash
POST http://localhost:8080/api/v1/workflows/execute
Content-Type: application/json

{
	"resourceId": "wf-rc1-demo",
	"inputs": { "user": "demo" }
}
```

6. Optional container startup:
```bash
docker compose up --build
```

## Next Steps
- docs/DEVELOPER_GUIDE.md
- docs/EXAMPLES.md
- docs/DEPLOYMENT_GUIDE.md
