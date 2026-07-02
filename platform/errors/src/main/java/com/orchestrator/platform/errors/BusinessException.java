package com.orchestrator.platform.errors;

import com.orchestrator.platform.common.model.ErrorCode;

import java.util.Map;

public final class BusinessException extends ApplicationException {
    public BusinessException(ErrorCode errorCode, String message, Map<String, Object> details) {
        super(errorCode, message, false, details);
    }
}