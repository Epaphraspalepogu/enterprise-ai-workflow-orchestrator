# Security

## Security Domains
- Supply chain security
- Runtime workload security
- Secrets and key management
- Network security
- Identity and access control
- Audit and compliance

## Implemented Assets
- OPA admission policy: deny mutable latest tags.
- Trivy and Grype scanner configs.
- SBOM generation script.
- Image signing script using Cosign.

## Controls
- No secret literals in runtime configuration for production.
- Container images pinned by digest in production values.
- Admission policies enforced in production clusters.
- TLS for ingress and service-to-service encryption where supported.
- Least-privilege RBAC and namespace boundaries.

## Security Pipeline Requirements
1. Static and dependency checks on every pull request.
2. Container vulnerability scanning on main and release.
3. SBOM generation and artifact retention per release.
4. Signature verification prior to deployment.

## Incident Response Security Hooks
- Alert on auth failure spikes.
- Alert on sudden policy denial surges.
- Alert on image drift or unsigned image deployment attempts.

## Compliance Readiness
- Audit logs are immutable and retained by policy.
- Trace and event lineage support investigation.
- Security evidence bundle includes scan reports, SBOM, signatures, and deployment metadata.
