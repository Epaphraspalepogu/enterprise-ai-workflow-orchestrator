package com.orchestrator.platform.registry.governance;

import com.orchestrator.platform.registry.domain.RegistryReference;

public interface ApprovalService {
    ApprovalRecord approve(RegistryReference reference, String approverId, String comments);
}