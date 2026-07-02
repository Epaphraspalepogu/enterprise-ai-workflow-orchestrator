package com.orchestrator.platform.config;

public enum ConfigLoadingStrategy {
    ENVIRONMENT_VARIABLES_FIRST,
    FILE_FIRST,
    SECRETS_MANAGER_FIRST
}