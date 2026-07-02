package com.orchestrator.platform.common.result;

import com.orchestrator.platform.common.model.ErrorCode;

import java.util.Map;

public record OperationResult<T>(
        boolean success,
        T data,
        ErrorCode errorCode,
        String message,
        Map<String, Object> details
) {

    public static <T> OperationResult<T> success(T data) {
        return new OperationResult<>(true, data, null, null, Map.of());
    }

    public static <T> OperationResult<T> failure(ErrorCode errorCode, String message, Map<String, Object> details) {
        return new OperationResult<>(false, null, errorCode, message, details);
    }
}