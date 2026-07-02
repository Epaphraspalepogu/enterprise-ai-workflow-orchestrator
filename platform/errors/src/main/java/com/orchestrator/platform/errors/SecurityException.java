package com.orchestrator.platform.errors;

import com.orchestrator.platform.common.model.ErrorCode;

import java.util.Map;

public final class SecurityException extends ApplicationException {
    public SecurityException(ErrorCode code, String message, Map<String, Object> details) {
        super(code, message, false, details);
    }
}