package com.orchestrator.platform.promptruntime.evaluation;

import com.orchestrator.platform.promptruntime.domain.model.PromptDefinition;

public record EvaluationRequest(PromptDefinition definition, EvaluationDataset dataset, EvaluationSuite suite) {
}