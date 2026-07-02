package com.orchestrator.platform.registry.governance;

import com.orchestrator.platform.registry.domain.RegistryReference;

public interface ReviewWorkflowService {
    ReviewRecord submitForReview(RegistryReference reference, String actorId, String comments);

    ReviewRecord review(RegistryReference reference, String reviewerId, String decision, String comments);
}