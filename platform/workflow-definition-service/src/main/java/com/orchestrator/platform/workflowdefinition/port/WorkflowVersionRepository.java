package com.orchestrator.platform.workflowdefinition.port;

import com.orchestrator.platform.coredomain.valueobject.Version;
import com.orchestrator.platform.coredomain.valueobject.WorkflowId;
import com.orchestrator.platform.coredomain.workflow.WorkflowVersion;

import java.util.List;

public interface WorkflowVersionRepository {
    List<WorkflowVersion> listVersions(WorkflowId workflowId);

    void saveVersion(WorkflowId workflowId, WorkflowVersion workflowVersion);

    WorkflowVersion findVersion(WorkflowId workflowId, Version version);
}