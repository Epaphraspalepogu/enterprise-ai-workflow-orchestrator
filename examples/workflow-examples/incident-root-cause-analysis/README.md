# Incident Root Cause Analysis

## Architecture Diagram
```mermaid
flowchart LR
  A[Incident Event] --> B[Collect Logs/Metrics/Traces]
  B --> C[Correlate Signals]
  C --> D[Generate RCA Hypothesis]
  D --> E[Publish Timeline]
```

## Execution Flow
1. Load correlated telemetry around incident window.
2. Correlate anomalous signals and dependency graph changes.
3. Generate root-cause hypothesis and confidence score.
4. Publish findings to incident timeline.

## Expected Outputs
- Correlated evidence bundle
- Root-cause hypothesis list
- Timeline update reference
