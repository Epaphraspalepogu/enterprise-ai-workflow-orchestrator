package com.orchestrator.platform.workflowdefinition.usecase;

import com.orchestrator.platform.workflowdefinition.command.ArchiveWorkflowCommand;
import com.orchestrator.platform.workflowdefinition.command.CreateWorkflowCommand;
import com.orchestrator.platform.workflowdefinition.command.DeleteWorkflowCommand;
import com.orchestrator.platform.workflowdefinition.command.DisableWorkflowCommand;
import com.orchestrator.platform.workflowdefinition.command.DuplicateWorkflowCommand;
import com.orchestrator.platform.workflowdefinition.command.EnableWorkflowCommand;
import com.orchestrator.platform.workflowdefinition.command.UpdateWorkflowMetadataCommand;
import com.orchestrator.platform.workflowdefinition.dto.WorkflowDetailsDto;

public interface WorkflowLifecycleUseCase {
    WorkflowDetailsDto createWorkflow(CreateWorkflowCommand command);

    WorkflowDetailsDto updateWorkflowMetadata(UpdateWorkflowMetadataCommand command);

    void deleteWorkflow(DeleteWorkflowCommand command);

    WorkflowDetailsDto duplicateWorkflow(DuplicateWorkflowCommand command);

    void archiveWorkflow(ArchiveWorkflowCommand command);

    void enableWorkflow(EnableWorkflowCommand command);

    void disableWorkflow(DisableWorkflowCommand command);
}