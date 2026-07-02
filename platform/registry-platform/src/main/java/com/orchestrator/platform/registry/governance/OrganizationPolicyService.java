package com.orchestrator.platform.registry.governance;

import com.orchestrator.platform.registry.domain.RegistryReference;

import java.util.List;

public interface OrganizationPolicyService {
    List<String> evaluate(RegistryReference reference, String organizationId);
}