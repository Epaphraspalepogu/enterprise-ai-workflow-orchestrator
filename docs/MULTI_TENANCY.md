# Multi-Tenancy Architecture

## Hierarchy
- Organization
- Workspace
- Project

## Isolation Model
- Tenant IDs propagated in all mutable and query operations.
- Namespace and policy boundaries isolate runtime workloads.
- Resource quotas can be enforced per tenant/workspace.
- Billing and token usage boundaries tracked by tenant/workspace/project.

## Identity Propagation
- Identity claims map to tenant and workspace scopes.
- Service-to-service calls carry tenant context metadata.
- Audit events include tenant and project identifiers.

## Operational Controls
- Namespace and RBAC partitioning
- Network policy segmentation
- Data and retrieval filter constraints by tenant context
