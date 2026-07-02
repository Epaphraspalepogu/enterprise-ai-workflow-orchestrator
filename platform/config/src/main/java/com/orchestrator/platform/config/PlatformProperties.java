package com.orchestrator.platform.config;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.validation.annotation.Validated;

import java.util.Map;

@Validated
@ConfigurationProperties(prefix = "platform")
public class PlatformProperties {

    @NotBlank
    private String serviceName;

    @NotBlank
    private String activeProfile;

    @NotNull
    private ConfigLoadingStrategy configLoadingStrategy = ConfigLoadingStrategy.ENVIRONMENT_VARIABLES_FIRST;

    private Map<String, FeatureFlagProperties> featureFlags = Map.of();

    public String getServiceName() {
        return serviceName;
    }

    public void setServiceName(String serviceName) {
        this.serviceName = serviceName;
    }

    public String getActiveProfile() {
        return activeProfile;
    }

    public void setActiveProfile(String activeProfile) {
        this.activeProfile = activeProfile;
    }

    public ConfigLoadingStrategy getConfigLoadingStrategy() {
        return configLoadingStrategy;
    }

    public void setConfigLoadingStrategy(ConfigLoadingStrategy configLoadingStrategy) {
        this.configLoadingStrategy = configLoadingStrategy;
    }

    public Map<String, FeatureFlagProperties> getFeatureFlags() {
        return featureFlags;
    }

    public void setFeatureFlags(Map<String, FeatureFlagProperties> featureFlags) {
        this.featureFlags = featureFlags;
    }

    public static class FeatureFlagProperties {
        private boolean enabled;
        @NotBlank
        private String owner;
        @NotBlank
        private String expiresOn;

        public boolean isEnabled() {
            return enabled;
        }

        public void setEnabled(boolean enabled) {
            this.enabled = enabled;
        }

        public String getOwner() {
            return owner;
        }

        public void setOwner(String owner) {
            this.owner = owner;
        }

        public String getExpiresOn() {
            return expiresOn;
        }

        public void setExpiresOn(String expiresOn) {
            this.expiresOn = expiresOn;
        }
    }
}