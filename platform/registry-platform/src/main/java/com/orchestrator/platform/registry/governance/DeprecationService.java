package com.orchestrator.platform.registry.governance;

import com.orchestrator.platform.registry.domain.RegistryReference;

public interface DeprecationService {
    RegistryReference deprecate(RegistryReference reference, String actorId, String reason);
}