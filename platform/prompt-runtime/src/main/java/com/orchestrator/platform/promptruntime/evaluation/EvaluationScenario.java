package com.orchestrator.platform.promptruntime.evaluation;

import java.util.Map;

public record EvaluationScenario(String scenarioId, String name, Map<String, Object> input) {
    public EvaluationScenario {
        input = input == null ? Map.of() : Map.copyOf(input);
    }
}