package com.orchestrator.platform.workflowdefinition.port;

import com.orchestrator.platform.coredomain.workflow.WorkflowAggregate;
import com.orchestrator.platform.coredomain.valueobject.WorkflowId;

import java.util.Optional;

public interface WorkflowRepository {
    WorkflowAggregate save(WorkflowAggregate workflowAggregate);

    Optional<WorkflowAggregate> findById(WorkflowId workflowId);

    void deleteById(WorkflowId workflowId);
}