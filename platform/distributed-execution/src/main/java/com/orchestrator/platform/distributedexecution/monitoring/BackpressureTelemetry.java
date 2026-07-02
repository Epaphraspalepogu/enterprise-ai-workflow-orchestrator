package com.orchestrator.platform.distributedexecution.monitoring;

public interface BackpressureTelemetry {
    void recordBackpressure(String queueName, int depth, int inFlight);
}