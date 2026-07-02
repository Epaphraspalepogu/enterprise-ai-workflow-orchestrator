package com.orchestrator.platform.promptruntime.evaluation;

import java.util.List;

public record EvaluationResult(boolean passed, List<EvaluationMetric> metrics, String summary) {
    public EvaluationResult {
        metrics = metrics == null ? List.of() : List.copyOf(metrics);
    }
}