package com.orchestrator.platform.promptruntime.execution;

public interface PromptRuntimeEventPublisher {
    void publish(PromptRuntimeEvent event);
}