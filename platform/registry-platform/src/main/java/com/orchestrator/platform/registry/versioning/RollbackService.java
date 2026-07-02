package com.orchestrator.platform.registry.versioning;

import com.orchestrator.platform.coredomain.valueobject.Version;
import com.orchestrator.platform.registry.domain.RegistryReference;

public interface RollbackService {
    RegistryReference rollback(String assetId, Version targetVersion, String reason, String actorId);
}