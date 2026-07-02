package com.orchestrator.platform.workflowdefinition.usecase;

import com.orchestrator.platform.workflowdefinition.command.CloneWorkflowVersionCommand;
import com.orchestrator.platform.workflowdefinition.command.CreateDraftVersionCommand;
import com.orchestrator.platform.workflowdefinition.command.PublishWorkflowVersionCommand;
import com.orchestrator.platform.workflowdefinition.command.RollbackWorkflowVersionCommand;
import com.orchestrator.platform.workflowdefinition.dto.VersionComparisonDto;
import com.orchestrator.platform.workflowdefinition.dto.VersionDetailsDto;
import com.orchestrator.platform.workflowdefinition.query.CompareWorkflowVersionsQuery;
import com.orchestrator.platform.workflowdefinition.query.ListWorkflowVersionsQuery;

import java.util.List;

public interface WorkflowVersionUseCase {
    VersionDetailsDto createDraft(CreateDraftVersionCommand command);

    VersionDetailsDto publishVersion(PublishWorkflowVersionCommand command);

    VersionDetailsDto rollbackVersion(RollbackWorkflowVersionCommand command);

    VersionDetailsDto cloneVersion(CloneWorkflowVersionCommand command);

    VersionComparisonDto compareVersions(CompareWorkflowVersionsQuery query);

    List<VersionDetailsDto> listVersions(ListWorkflowVersionsQuery query);
}