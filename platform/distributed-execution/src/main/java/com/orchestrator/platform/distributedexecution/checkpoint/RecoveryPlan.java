package com.orchestrator.platform.distributedexecution.checkpoint;

import java.util.List;

public record RecoveryPlan(ResumeToken resumeToken, RecoveryStrategy strategy, List<String> steps) {
    public RecoveryPlan {
        steps = steps == null ? List.of() : List.copyOf(steps);
    }
}