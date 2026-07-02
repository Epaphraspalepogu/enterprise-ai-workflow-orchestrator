package com.orchestrator.platform.workflowdefinition.port;

import com.orchestrator.platform.workflowdefinition.event.WorkflowDefinitionAppEvent;

public interface EventPublisher {
    void publish(WorkflowDefinitionAppEvent event);
}