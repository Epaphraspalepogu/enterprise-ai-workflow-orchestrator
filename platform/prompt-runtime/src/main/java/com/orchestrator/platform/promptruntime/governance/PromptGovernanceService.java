package com.orchestrator.platform.promptruntime.governance;

import com.orchestrator.platform.promptruntime.domain.model.PromptDefinition;

import java.util.List;

public interface PromptGovernanceService {
    void validatePublishing(PromptDefinition definition, List<PublishingRule> rules, List<ApprovalRecord> approvals);
}