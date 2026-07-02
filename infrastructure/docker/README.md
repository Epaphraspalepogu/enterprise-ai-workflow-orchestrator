# Container Platform

This directory provides production-oriented Docker assets for local and cloud-native deployments.

## Services with Dockerfiles

- ai-studio
- api-platform
- workflow-definition-service
- workflow-execution-engine
- distributed-execution
- registry-platform
- agent-runtime
- tool-runtime
- prompt-runtime
- knowledge-memory-runtime

## Compose profiles

- `docker-compose.dev.yml`
- `docker-compose.test.yml`
- `docker-compose.full.yml`
- `docker-compose.minimal.yml`
- `docker-compose.observability.yml`

## Usage

```bash
docker compose -f infrastructure/docker/docker-compose.full.yml up -d
```