package com.orchestrator.platform.registry.security;

import com.orchestrator.platform.registry.domain.RegistryReference;

public interface PolicyAttachmentService {
    void attachPolicy(RegistryReference assetReference, RegistryReference policyReference, String actorId);

    void detachPolicy(RegistryReference assetReference, RegistryReference policyReference, String actorId);
}