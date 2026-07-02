package com.orchestrator.platform.common.model;

public enum ErrorCode {
    VALIDATION_ERROR,
    AUTHENTICATION_ERROR,
    AUTHORIZATION_ERROR,
    POLICY_DENIED,
    NOT_FOUND,
    CONFLICT,
    RATE_LIMITED,
    DEPENDENCY_FAILURE,
    INTERNAL_ERROR
}