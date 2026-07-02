package com.orchestrator.platform.registry.versioning;

import com.orchestrator.platform.coredomain.valueobject.Version;
import com.orchestrator.platform.registry.domain.RegistryReference;

public interface VersionComparisonService {
    VersionDiff compare(RegistryReference reference, Version from, Version to);
}