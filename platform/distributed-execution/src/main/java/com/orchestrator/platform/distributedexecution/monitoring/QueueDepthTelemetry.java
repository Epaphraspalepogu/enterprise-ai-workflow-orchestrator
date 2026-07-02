package com.orchestrator.platform.distributedexecution.monitoring;

public interface QueueDepthTelemetry {
    void recordDepth(String queueName, int depth);
}