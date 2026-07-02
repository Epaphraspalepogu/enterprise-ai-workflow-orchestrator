package com.orchestrator.platform.coredomain.workflow;

import com.orchestrator.platform.coredomain.valueobject.Expression;
import com.orchestrator.platform.coredomain.valueobject.TriggerType;

public record WorkflowTrigger(TriggerType type, Expression expression) {
    public WorkflowTrigger {
        if (type == null) {
            throw new IllegalArgumentException("trigger type must not be null");
        }
    }
}