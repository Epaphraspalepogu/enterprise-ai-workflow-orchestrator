package com.orchestrator.platform.distributedexecution.faulttolerance;

import com.orchestrator.platform.distributedexecution.worker.WorkerFailure;

public interface WorkerFailoverStrategy {
    String selectReplacementWorker(WorkerFailure failure);
}