package com.orchestrator.platform.config.flags;

import com.orchestrator.platform.config.PlatformProperties;

import java.util.Map;
import java.util.Objects;

public final class InMemoryFeatureFlagService implements FeatureFlagService {

    private final Map<String, PlatformProperties.FeatureFlagProperties> flags;

    public InMemoryFeatureFlagService(Map<String, PlatformProperties.FeatureFlagProperties> flags) {
        this.flags = Objects.requireNonNull(flags, "flags must not be null");
    }

    @Override
    public boolean isEnabled(String flagKey) {
        PlatformProperties.FeatureFlagProperties flag = flags.get(flagKey);
        return flag != null && flag.isEnabled();
    }
}