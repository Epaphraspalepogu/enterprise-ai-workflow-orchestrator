package com.orchestrator.platform.config;

import com.orchestrator.platform.config.flags.FeatureFlagService;
import com.orchestrator.platform.config.flags.InMemoryFeatureFlagService;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@EnableConfigurationProperties(PlatformProperties.class)
public class PlatformConfiguration {

    @Bean
    public FeatureFlagService featureFlagService(PlatformProperties properties) {
        return new InMemoryFeatureFlagService(properties.getFeatureFlags());
    }
}