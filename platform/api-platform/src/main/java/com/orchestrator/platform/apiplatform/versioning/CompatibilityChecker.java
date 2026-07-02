package com.orchestrator.platform.apiplatform.versioning;

public interface CompatibilityChecker {
    boolean isCompatible(ApiVersion consumerVersion, ApiVersion providerVersion);
}