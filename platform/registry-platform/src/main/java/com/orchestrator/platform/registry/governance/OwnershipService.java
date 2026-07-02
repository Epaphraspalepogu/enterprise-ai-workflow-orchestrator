package com.orchestrator.platform.registry.governance;

import com.orchestrator.platform.registry.domain.RegistryOwner;
import com.orchestrator.platform.registry.domain.RegistryReference;

public interface OwnershipService {
    RegistryOwner ownerOf(RegistryReference reference);

    RegistryOwner transferOwnership(RegistryReference reference, RegistryOwner newOwner, String actorId);
}