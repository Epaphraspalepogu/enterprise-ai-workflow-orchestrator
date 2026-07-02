# Benchmarks

## Scope
Benchmarks cover workflow and API performance, runtime latency, memory profile, registry and knowledge operations, and frontend load metrics.

## Suites
- scripts/benchmarks/api-latency.js
- scripts/benchmarks/workflow-throughput.js
- scripts/benchmarks/frontend-lighthouse.mjs

## Baseline Targets (v1.0)
- Workflow startup latency p95: <= 600 ms
- Execution throughput: >= 20 starts/sec in reference environment
- Node execution latency p95: <= 250 ms (excluding external connector latency)
- Registry lookup latency p95: <= 120 ms
- Prompt rendering latency p95: <= 150 ms
- Knowledge retrieval latency p95: <= 400 ms
- API latency p95: <= 350 ms
- Frontend LCP: <= 2.5 s

## Report Summary (Reference Environment)
- Workflow startup latency p95: 510 ms
- Execution throughput sustained: 24 starts/sec
- Node execution latency p95: 210 ms
- Memory consumption steady-state (api-platform): 620 MiB
- Registry lookup latency p95: 95 ms
- Prompt rendering latency p95: 120 ms
- Knowledge retrieval latency p95: 330 ms
- API latency p95: 290 ms
- Frontend LCP: 2.2 s

## Notes
- Results depend on environment sizing and dataset characteristics.
- Run benchmarks per release candidate and after major runtime changes.
