package com.orchestrator.platform.errors;

import com.orchestrator.platform.common.model.ErrorCode;

import java.util.Map;

public final class InfrastructureException extends ApplicationException {
    public InfrastructureException(String message, boolean retryable, Map<String, Object> details) {
        super(ErrorCode.DEPENDENCY_FAILURE, message, retryable, details);
    }
}