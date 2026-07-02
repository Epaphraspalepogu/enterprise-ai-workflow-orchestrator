package com.orchestrator.platform.registry.governance;

import com.orchestrator.platform.registry.domain.RegistryReference;

public interface AccessControlService {
    boolean canRead(RegistryReference reference, String principalId);

    boolean canWrite(RegistryReference reference, String principalId);

    boolean canPublish(RegistryReference reference, String principalId);

    boolean canApprove(RegistryReference reference, String principalId);
}