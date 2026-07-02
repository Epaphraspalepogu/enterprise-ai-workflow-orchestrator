package com.orchestrator.platform.knowledgememoryruntime.observability;

import java.time.Duration;

public interface RetrievalLatencyTelemetry {
    void record(Duration duration);
}