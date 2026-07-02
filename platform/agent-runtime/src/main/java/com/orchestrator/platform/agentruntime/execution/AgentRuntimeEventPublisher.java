package com.orchestrator.platform.agentruntime.execution;

public interface AgentRuntimeEventPublisher {
    void publish(AgentRuntimeEvent event);
}