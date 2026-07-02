# Deployment Guide

## 1. Purpose
Define supported deployment models and environment-specific operational requirements.

## 2. Deployment Models
- Local Development
- Docker Compose
- Kubernetes
- Helm-based Kubernetes
- Enterprise On-Premises
- Cloud Managed Deployment
- Hybrid Cloud

## 3. Deployment Architecture
Logical layers:
- edge and ingress
- control-plane services
- execution-plane services
- stateful infrastructure
- observability stack
- security integrations

Runtime separation:
- control-plane and execution-plane workloads are deployed in separate namespaces or equivalent isolation boundaries.

## 4. Local Development Model
Use case:
- rapid developer onboarding and contract validation

Characteristics:
- reduced service profile
- mocked external integrations
- seeded sample data and workflows
- local registry and test credentials

RC1 local startup:
```bash
mvn clean install
mvn -pl applications/orchestration-server spring-boot:run

cd web/ai-studio
npm ci
npm run dev
```

## 5. Docker Compose Model
Use case:
- reproducible local integration testing

Characteristics:
- all core dependencies containerized
- deterministic startup ordering
- optional profiles for minimal and full-stack runs
- persistent local volumes for debugging

RC1 compose command from repository root:
```bash
docker compose up --build
```

Compose file:
- `docker-compose.yml` (root)

## 6. Kubernetes Model
Use case:
- production and enterprise-grade staging

Requirements:
- multi-zone node pools
- separate node pools for control and execution workloads
- horizontal pod autoscaling enabled
- ingress with TLS termination
- network policies enabled

Operational controls:
- readiness and liveness probes
- resource requests and limits
- disruption budgets
- rollout strategies with canary or blue-green

## 7. Helm Chart Model
Use case:
- standardized deployment packaging for SaaS and self-hosted users

Helm expectations:
- values split by environment profile
- secure defaults for production
- optional modules controlled by feature toggles
- compatibility matrix by chart version and platform version

## 8. Enterprise On-Premises Model
Use case:
- regulated enterprise environments

Requirements:
- private registry support
- offline package installation option
- external IdP integration
- external secret manager integration
- controlled egress for tool connectors

Operational notes:
- provide preflight environment validation checklist
- provide architecture reference for air-gapped and restricted network deployments

## 9. Cloud Deployment Model
Use case:
- managed SaaS and enterprise cloud tenants

Requirements:
- managed Kubernetes or equivalent
- managed database and messaging tiers with HA
- centralized observability and SIEM integration
- cloud key management integration

## 10. Hybrid Cloud Model
Use case:
- control-plane managed centrally with customer-hosted execution planes

Requirements:
- secure control-plane to execution-plane communication
- tenant data boundary and residency enforcement
- federated observability and audit aggregation

## 11. Environment Configuration Strategy
Configuration tiers:
- global defaults
- environment overrides
- tenant and workspace scoped settings

Configuration principles:
- no hardcoded secrets
- schema-validated config values
- immutable artifact with externalized runtime config

## 12. Environment Variables and Config Categories
Core categories:
- service identity and auth
- data store endpoints
- queue and scheduler settings
- policy enforcement modes
- observability endpoints
- feature flags
- scaling and backpressure thresholds

Rules:
- every variable has description, default policy, and sensitivity class
- sensitive variables are references to secret material

## 13. Infrastructure Requirements
Minimum production requirements:
- redundant ingress and load balancing
- durable relational store with PITR
- replicated Kafka cluster
- Redis cluster with persistence strategy
- object and vector storage with backup and encryption
- Prometheus, Grafana, and tracing backend

## 14. Pre-Deployment Checklist
- environment conformance validated
- network and security controls validated
- database and messaging baseline health validated
- secrets and key access validated
- policy and audit integrations validated

## 15. Post-Deployment Verification
- service readiness checks passing
- synthetic workflow execution passing
- approval flow and audit events validated
- dashboard and alert routes verified

## 16. Deployment Failure and Rollback
Rollback triggers:
- health check failures beyond threshold
- SLO burn anomalies after release
- critical policy or security regression

Rollback actions:
- revert deployment version
- restore prior config snapshot
- confirm stateful compatibility and re-run verification suite
