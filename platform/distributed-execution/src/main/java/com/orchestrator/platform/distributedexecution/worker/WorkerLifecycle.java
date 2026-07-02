package com.orchestrator.platform.distributedexecution.worker;

public enum WorkerLifecycle {
    REGISTERED,
    STARTING,
    RUNNING,
    DRAINING,
    STOPPED,
    FAILED
}