package com.orchestrator.platform.promptruntime.evaluation;

import java.util.List;
import java.util.Map;

public record EvaluationDataset(String datasetId, List<Map<String, Object>> records) {
    public EvaluationDataset {
        records = records == null ? List.of() : List.copyOf(records);
    }
}