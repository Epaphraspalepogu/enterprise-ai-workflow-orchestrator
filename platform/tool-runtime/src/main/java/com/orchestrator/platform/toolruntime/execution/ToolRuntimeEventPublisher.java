package com.orchestrator.platform.toolruntime.execution;

public interface ToolRuntimeEventPublisher {
    void publish(ToolRuntimeEvent event);
}