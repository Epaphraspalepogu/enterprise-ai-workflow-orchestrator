# Performance and Resilience

## Objectives
- Keep control-plane and execution-plane latency within SLO.
- Maintain stable throughput under burst load.
- Ensure graceful degradation when dependencies fail.

## Test Layers
- Load tests for sustained traffic.
- Stress tests for breaking points and recovery behavior.
- Soak tests for memory/resource leak detection.
- Chaos tests for pod/node/dependency failures.

## Current Scripts
- infrastructure/scripts/load-test-k6.js
- infrastructure/scripts/chaos-kill-pod.ps1
- infrastructure/scripts/backup-postgres.sh
- infrastructure/scripts/restore-postgres.sh

## Capacity Planning Inputs
- Peak concurrent workflows
- Average and p95 step duration
- Token consumption profile
- Connector response distributions

## Resilience Patterns
- Retries with jitter and bounded backoff
- Circuit breakers for unstable connectors
- Bulkheads between control and execution planes
- Dead-letter handling with replay

## Verification Criteria
- p95 latency target maintained under expected load.
- No sustained queue growth at steady-state throughput.
- Recovery to baseline after induced chaos events.
