package com.orchestrator.platform.errors;

import com.orchestrator.platform.common.model.ErrorCode;

import java.util.EnumMap;
import java.util.Map;

public final class ErrorHttpStatusMapper {

    private static final Map<ErrorCode, Integer> CODE_TO_STATUS = new EnumMap<>(ErrorCode.class);

    static {
        CODE_TO_STATUS.put(ErrorCode.VALIDATION_ERROR, 400);
        CODE_TO_STATUS.put(ErrorCode.AUTHENTICATION_ERROR, 401);
        CODE_TO_STATUS.put(ErrorCode.AUTHORIZATION_ERROR, 403);
        CODE_TO_STATUS.put(ErrorCode.POLICY_DENIED, 403);
        CODE_TO_STATUS.put(ErrorCode.NOT_FOUND, 404);
        CODE_TO_STATUS.put(ErrorCode.CONFLICT, 409);
        CODE_TO_STATUS.put(ErrorCode.RATE_LIMITED, 429);
        CODE_TO_STATUS.put(ErrorCode.DEPENDENCY_FAILURE, 503);
        CODE_TO_STATUS.put(ErrorCode.INTERNAL_ERROR, 500);
    }

    private ErrorHttpStatusMapper() {
    }

    public static int statusFor(ErrorCode errorCode) {
        return CODE_TO_STATUS.getOrDefault(errorCode, 500);
    }
}