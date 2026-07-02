package com.orchestrator.platform.workflowdefinition.usecase;

import com.orchestrator.platform.workflowdefinition.command.AddEdgeCommand;
import com.orchestrator.platform.workflowdefinition.command.AddNodeCommand;
import com.orchestrator.platform.workflowdefinition.command.ConfigureNodeCommand;
import com.orchestrator.platform.workflowdefinition.command.CreateVariableCommand;
import com.orchestrator.platform.workflowdefinition.command.DeleteVariableCommand;
import com.orchestrator.platform.workflowdefinition.command.MoveNodeCommand;
import com.orchestrator.platform.workflowdefinition.command.RemoveEdgeCommand;
import com.orchestrator.platform.workflowdefinition.command.RemoveNodeCommand;
import com.orchestrator.platform.workflowdefinition.command.UpdateEdgeCommand;
import com.orchestrator.platform.workflowdefinition.command.UpdateNodeCommand;
import com.orchestrator.platform.workflowdefinition.command.UpdateVariableCommand;
import com.orchestrator.platform.workflowdefinition.dto.ValidationReportDto;

public interface WorkflowStructureUseCase {
    void addNode(AddNodeCommand command);

    void removeNode(RemoveNodeCommand command);

    void updateNode(UpdateNodeCommand command);

    void moveNode(MoveNodeCommand command);

    void configureNode(ConfigureNodeCommand command);

    ValidationReportDto validateNode(String workflowId);

    void addEdge(AddEdgeCommand command);

    void removeEdge(RemoveEdgeCommand command);

    void updateEdge(UpdateEdgeCommand command);

    ValidationReportDto validateConnections(String workflowId);

    void createVariable(CreateVariableCommand command);

    void deleteVariable(DeleteVariableCommand command);

    void updateVariable(UpdateVariableCommand command);
}