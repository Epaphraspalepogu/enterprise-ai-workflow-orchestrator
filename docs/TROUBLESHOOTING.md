# Troubleshooting

## Build Failures
- Verify Java and Maven versions.
- Build targeted modules with -pl and -am.
- Check known limitation for core-domain type mismatch in v1.0 notes.

## Frontend Failures
- Ensure Node.js 22+.
- Reinstall dependencies with npm ci.
- Run lint/test/build to isolate issue stage.

## Deployment Issues
- Validate Helm values schema and chart rendering.
- Verify Kubernetes namespace, secrets, and ingress settings.
- Confirm Terraform provider credentials and region/project variables.

## Runtime Issues
- Inspect trace IDs and correlation IDs in logs.
- Check policy decisions and approval checkpoints.
- Validate connector auth and rate limits.

## Performance Issues
- Run benchmark suites under scripts/benchmarks.
- Compare against baselines in docs/BENCHMARKS.md.
