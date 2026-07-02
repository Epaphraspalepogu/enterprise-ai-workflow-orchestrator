package com.orchestrator.platform.config.flags;

public interface FeatureFlagService {
    boolean isEnabled(String flagKey);
}