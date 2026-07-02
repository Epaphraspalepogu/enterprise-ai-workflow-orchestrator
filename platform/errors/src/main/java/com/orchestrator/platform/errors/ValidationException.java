package com.orchestrator.platform.errors;

import com.orchestrator.platform.common.model.ErrorCode;

import java.util.Map;

public final class ValidationException extends ApplicationException {
    public ValidationException(String message, Map<String, Object> details) {
        super(ErrorCode.VALIDATION_ERROR, message, false, details);
    }
}