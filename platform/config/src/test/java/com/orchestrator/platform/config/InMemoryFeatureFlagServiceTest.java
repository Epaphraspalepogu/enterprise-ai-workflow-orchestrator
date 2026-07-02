package com.orchestrator.platform.config;

import com.orchestrator.platform.config.flags.InMemoryFeatureFlagService;
import org.junit.jupiter.api.Test;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertTrue;

class InMemoryFeatureFlagServiceTest {

    @Test
    void shouldResolveEnabledFlag() {
        PlatformProperties.FeatureFlagProperties flag = new PlatformProperties.FeatureFlagProperties();
        flag.setEnabled(true);
        flag.setOwner("platform-team");
        flag.setExpiresOn("2027-01-01");

        InMemoryFeatureFlagService service = new InMemoryFeatureFlagService(Map.of("foundation.enabled", flag));

        assertTrue(service.isEnabled("foundation.enabled"));
    }
}