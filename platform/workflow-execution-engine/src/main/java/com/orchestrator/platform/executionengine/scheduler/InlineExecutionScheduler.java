package com.orchestrator.platform.executionengine.scheduler;

import java.time.Duration;

public final class InlineExecutionScheduler implements ExecutionScheduler {
    @Override
    public void schedule(Runnable command, Duration delay) {
        command.run();
    }
}