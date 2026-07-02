package com.orchestrator.platform.errors;

import com.orchestrator.platform.common.model.ErrorCode;

import java.util.Map;

public abstract class ApplicationException extends RuntimeException {

    private final ErrorCode errorCode;
    private final boolean retryable;
    private final Map<String, Object> details;

    protected ApplicationException(ErrorCode errorCode, String message, boolean retryable, Map<String, Object> details) {
        super(message);
        this.errorCode = errorCode;
        this.retryable = retryable;
        this.details = details == null ? Map.of() : Map.copyOf(details);
    }

    public ErrorCode getErrorCode() {
        return errorCode;
    }

    public boolean isRetryable() {
        return retryable;
    }

    public Map<String, Object> getDetails() {
        return details;
    }
}