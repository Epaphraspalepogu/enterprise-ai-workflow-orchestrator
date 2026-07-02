package com.orchestrator.platform.errors;

import com.orchestrator.platform.common.model.ErrorCode;

import java.util.Map;

public final class RetryableException extends ApplicationException {
    public RetryableException(ErrorCode code, String message, Map<String, Object> details) {
        super(code, message, true, details);
    }
}