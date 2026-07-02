package com.orchestrator.platform.registry.governance;

import com.orchestrator.platform.registry.domain.RegistryReference;

public interface PublishingService {
    RegistryReference publish(RegistryReference reference, String actorId);
}