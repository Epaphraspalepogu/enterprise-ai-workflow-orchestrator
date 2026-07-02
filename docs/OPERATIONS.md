# Operations

## Scope
Operational readiness for daily platform operation, reliability engineering, and incident response.

## Core Runbooks
- Service startup/shutdown
- Workflow execution failures
- Queue backlog
- Worker instability
- Database/Kafka/Redis failures
- Authentication failures
- Latency and memory regressions
- Disaster recovery and upgrades

## SRE Practices
- Service level objectives with monthly error budgets.
- On-call routing by alert class and severity.
- Post-incident reviews with tracked corrective actions.
- Game days for recovery and failover verification.

## Performance and Resilience Tooling
- k6 load test script for baseline API checks.
- Chaos pod termination helper for resiliency testing.
- Backup and restore scripts for PostgreSQL.

## Operational Cadence
- Daily: health and alert review.
- Weekly: cost and capacity review.
- Monthly: resilience review and dependency patch cycle.
- Quarterly: disaster recovery drill and runbook certification.

## Golden Signals
- Traffic
- Error rate
- Latency
- Saturation

## Exit Criteria for Production Change
1. CI and security pipelines are green.
2. Infrastructure validation checks are green.
3. Synthetic workflow smoke tests pass.
4. Rollback procedure and owner are confirmed.
