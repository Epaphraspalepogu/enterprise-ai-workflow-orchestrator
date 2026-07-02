package com.orchestrator.platform.toolruntime.error;

public final class RateLimitException extends ToolRuntimeException {
    public RateLimitException(String message) {
        super(message);
    }
}