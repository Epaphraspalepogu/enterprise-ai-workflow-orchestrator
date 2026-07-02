package com.orchestrator.platform.executionengine.scheduler;

import java.time.Duration;

public interface ExecutionScheduler {
    void schedule(Runnable command, Duration delay);
}