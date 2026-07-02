package com.orchestrator.platform.toolruntime.domain.model;

public enum ToolState {
    CREATED,
    INITIALIZED,
    READY,
    EXECUTING,
    WAITING,
    RETRYING,
    FAILED,
    CANCELLED,
    COMPLETED
}