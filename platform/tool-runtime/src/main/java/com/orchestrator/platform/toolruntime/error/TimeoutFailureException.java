package com.orchestrator.platform.toolruntime.error;

public final class TimeoutFailureException extends ToolRuntimeException {
    public TimeoutFailureException(String message) {
        super(message);
    }
}