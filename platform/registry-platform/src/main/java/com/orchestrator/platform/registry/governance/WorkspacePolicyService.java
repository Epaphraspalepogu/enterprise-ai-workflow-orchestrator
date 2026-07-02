package com.orchestrator.platform.registry.governance;

import com.orchestrator.platform.registry.domain.RegistryReference;

import java.util.List;

public interface WorkspacePolicyService {
    List<String> evaluate(RegistryReference reference, String workspaceId);
}