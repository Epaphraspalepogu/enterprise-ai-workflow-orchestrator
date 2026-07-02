package com.orchestrator.platform.distributedexecution.loadbalancing;

import com.orchestrator.platform.distributedexecution.worker.WorkerMetadata;

import java.util.List;
import java.util.Map;

public interface LoadBalancingStrategy {
    String strategyName();

    WorkerMetadata select(List<WorkerMetadata> workers, Map<String, Object> context);
}