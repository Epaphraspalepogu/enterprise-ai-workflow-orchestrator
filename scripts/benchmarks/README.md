# Benchmark Suite

This suite measures:
- workflow startup latency
- execution throughput
- node execution latency
- memory consumption
- registry lookup latency
- prompt rendering latency
- knowledge retrieval latency
- API latency
- frontend load performance

## Run
```bash
# API and workflow benchmarks
k6 run scripts/benchmarks/api-latency.js
k6 run scripts/benchmarks/workflow-throughput.js

# Frontend performance (Lighthouse CI if installed)
node scripts/benchmarks/frontend-lighthouse.mjs
```
