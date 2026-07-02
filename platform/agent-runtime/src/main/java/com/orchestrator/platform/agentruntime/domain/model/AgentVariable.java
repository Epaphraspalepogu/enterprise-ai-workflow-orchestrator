package com.orchestrator.platform.agentruntime.domain.model;

public record AgentVariable(String name, Object value, boolean sensitive) {
}