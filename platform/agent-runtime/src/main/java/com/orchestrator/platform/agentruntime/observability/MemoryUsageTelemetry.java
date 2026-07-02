package com.orchestrator.platform.agentruntime.observability;

import com.orchestrator.platform.agentruntime.memory.MemoryType;

public interface MemoryUsageTelemetry {
    void recordMemoryRead(MemoryType type, int count);

    void recordMemoryWrite(MemoryType type, int count);
}