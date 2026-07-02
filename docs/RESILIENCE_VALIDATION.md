# Resilience Validation

## Automated Scenarios
- Worker failover
- Checkpoint recovery
- Retry behavior
- Scheduler recovery
- Node failures
- Backpressure
- Graceful shutdown
- Chaos scenarios
- Disaster recovery

## Automation Assets
- scripts/resilience/run-all.ps1
- scripts/resilience/expected-outcomes.md
- infrastructure/scripts/chaos-kill-pod.ps1
- infrastructure/scripts/backup-postgres.sh
- infrastructure/scripts/restore-postgres.sh

## Expected Outcomes
See scripts/resilience/expected-outcomes.md for pass criteria.

## Acceptance
A release candidate passes when all scenarios meet expected outcomes with no data-loss defects.
