package com.orchestrator.platform.toolruntime.error;

public class ToolRuntimeException extends RuntimeException {
    public ToolRuntimeException(String message) {
        super(message);
    }

    public ToolRuntimeException(String message, Throwable cause) {
        super(message, cause);
    }
}