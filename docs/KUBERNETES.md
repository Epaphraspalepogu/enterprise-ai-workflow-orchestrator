# Kubernetes Deployment

## Layout
- Base manifests: infrastructure/kubernetes/base
- Environment overlays: infrastructure/kubernetes/overlays/{local,single-node,enterprise,production}

## Core Objects
- Namespace + service accounts
- RBAC roles and bindings
- ConfigMap and Secret templates
- Deployments and StatefulSets
- Services and Ingress
- HPA and PDB
- NetworkPolicy, ResourceQuota, LimitRange

## Recommended Commands
```bash
# Render base
kustomize build infrastructure/kubernetes/base

# Render production overlay
kustomize build infrastructure/kubernetes/overlays/production

# Apply production overlay
kubectl apply -k infrastructure/kubernetes/overlays/production

# Dry-run validation
kubectl apply -k infrastructure/kubernetes/overlays/production --dry-run=server
```

## Operational Requirements
- Distinct node pools for control plane and execution workloads.
- Requests/limits configured for all workloads.
- Probe endpoints enabled and monitored.
- Network policies deny by default, allow explicit service flows.
- Autoscaling enabled for critical stateless services.

## Rollout Guidance
- Use rolling updates by default.
- Enable canary for high-risk API changes.
- Enable blue/green for low-risk cutovers where capacity allows double-running.

## Failure Domains
- Use multi-zone clusters for production.
- Ensure stateful dependencies use managed HA equivalents or anti-affinity and backup strategy.
- Use PDB to preserve quorum during voluntary disruptions.
