package com.orchestrator.platform.promptruntime.evaluation;

import java.util.List;

public record EvaluationSuite(String suiteId, List<EvaluationScenario> scenarios) {
    public EvaluationSuite {
        scenarios = scenarios == null ? List.of() : List.copyOf(scenarios);
    }
}