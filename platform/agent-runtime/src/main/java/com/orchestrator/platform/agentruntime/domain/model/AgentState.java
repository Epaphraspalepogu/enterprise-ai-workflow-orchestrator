package com.orchestrator.platform.agentruntime.domain.model;

public enum AgentState {
    CREATED,
    INITIALIZED,
    READY,
    RUNNING,
    WAITING,
    TOOL_CALL,
    MEMORY_LOOKUP,
    MODEL_INFERENCE,
    VALIDATION,
    COMPLETED,
    FAILED,
    RETRYING,
    CANCELLED
}