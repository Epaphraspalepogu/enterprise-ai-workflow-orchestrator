# Cloud Platform

## Purpose
Define provider-independent cloud and production infrastructure for the AI Workflow Orchestrator.

## Supported Deployment Targets
- Local development
- Docker Compose
- Kubernetes (any CNCF-compliant distro)
- Enterprise on-premises Kubernetes
- AWS, Azure, GCP managed Kubernetes

## Provider-Independent Architecture
```mermaid
flowchart LR
  U[Users / Systems] --> I[Ingress + WAF]
  I --> CP[Control Plane Services]
  I --> EP[Execution Plane Services]
  CP --> DB[(PostgreSQL)]
  CP --> MQ[(Kafka)]
  CP --> CA[(Redis)]
  CP --> OB[(Object Storage)]
  EP --> DB
  EP --> MQ
  EP --> CA
  CP --> OTEL[OpenTelemetry Collector]
  EP --> OTEL
  OTEL --> J[Jaeger]
  OTEL --> P[Prometheus]
  CP --> L[Loki]
  EP --> L
```

## Runtime Profiles
- Local: single-node, minimal replicas, optional dependencies.
- Staging: production-like with smaller limits and synthetic load.
- Production: HA, multi-zone, autoscaling, strict network policy and policy enforcement.
- Enterprise: integrates with customer IdP, customer secret manager, private registry.

## Infrastructure Components
- Container images in infrastructure/docker/services.
- Docker Compose profiles for local/dev/test/full/observability.
- Kubernetes base + overlays in infrastructure/kubernetes.
- Helm package in infrastructure/helm/orchestrator-platform.
- Terraform modules and cloud environments in infrastructure/terraform.
- CI/CD workflows in .github/workflows.

## Rollout and Reliability
- Default strategy: rolling update.
- Optional canary deployment for API platform.
- Optional blue/green active service strategy for API platform.
- Pod disruption budgets and horizontal autoscaling for resilience.

## Security Baseline
- Non-root container runtime.
- Secret injection through secret stores.
- Signed images and SBOM generation.
- Policy-as-code gates via OPA.
- Vulnerability scanning in CI and pre-release stages.

## Validation Matrix
- Helm: lint and template rendering.
- Kubernetes: kustomize build and server-side dry-run.
- Terraform: fmt, init (backend disabled in CI), validate.
- Applications: backend package build, frontend lint/test/build.

## Cloud Onboarding Checklist
1. Provision network, cluster, database, monitoring, secrets, identity via Terraform environment.
2. Configure DNS and ingress certificates.
3. Configure container registry and image pull credentials.
4. Deploy with Helm values for target environment.
5. Verify synthetic workflows, alerts, dashboards, and rollback path.
