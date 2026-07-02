package com.orchestrator.platform.toolruntime.pipeline;

import com.orchestrator.platform.toolruntime.domain.model.ToolRequest;
import com.orchestrator.platform.toolruntime.policy.PolicyDecision;

import java.util.List;

public interface PolicyEvaluationStage {
    List<PolicyDecision> evaluate(ToolRequest request);
}