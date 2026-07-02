package com.orchestrator.platform.workflowdefinition.event;

import java.time.Instant;
import java.util.Map;

public record WorkflowDefinitionAppEvent(String name, String workflowId, String actor, Instant occurredAt,
                                         Map<String, Object> payload) {
}