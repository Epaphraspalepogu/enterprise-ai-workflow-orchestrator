# Resilience Validation Suite

Automated scenarios:
- worker failover
- checkpoint recovery
- retry behavior
- scheduler recovery
- node failures
- backpressure
- graceful shutdown
- chaos scenarios
- disaster recovery

## Run
Use PowerShell on Windows:
```powershell
pwsh -File scripts/resilience/run-all.ps1 -Namespace orchestrator-platform
```
