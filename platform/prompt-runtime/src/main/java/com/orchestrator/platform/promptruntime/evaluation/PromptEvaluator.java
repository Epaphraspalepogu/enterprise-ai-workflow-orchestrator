package com.orchestrator.platform.promptruntime.evaluation;

public interface PromptEvaluator {
    EvaluationResult evaluate(EvaluationRequest request);
}