package com.orchestrator.platform.toolruntime.error;

public final class ValidationFailureException extends ToolRuntimeException {
    public ValidationFailureException(String message) {
        super(message);
    }
}