package com.orchestrator.platform.agentruntime.domain.model;

public record AgentLifecycleTransition(AgentState from, AgentState to) {
}