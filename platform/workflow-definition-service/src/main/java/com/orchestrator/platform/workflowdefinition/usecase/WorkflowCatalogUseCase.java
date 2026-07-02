package com.orchestrator.platform.workflowdefinition.usecase;

import com.orchestrator.platform.workflowdefinition.command.AddTagsCommand;
import com.orchestrator.platform.workflowdefinition.command.ImportWorkflowCommand;
import com.orchestrator.platform.workflowdefinition.command.InstantiateTemplateCommand;
import com.orchestrator.platform.workflowdefinition.command.RemoveTagsCommand;
import com.orchestrator.platform.workflowdefinition.command.SaveAsTemplateCommand;
import com.orchestrator.platform.workflowdefinition.dto.SearchResultsDto;
import com.orchestrator.platform.workflowdefinition.dto.TemplateDto;
import com.orchestrator.platform.workflowdefinition.dto.ValidationReportDto;
import com.orchestrator.platform.workflowdefinition.dto.WorkflowDetailsDto;
import com.orchestrator.platform.workflowdefinition.query.ExportWorkflowQuery;
import com.orchestrator.platform.workflowdefinition.query.GetWorkflowDetailsQuery;
import com.orchestrator.platform.workflowdefinition.query.SearchTagsQuery;
import com.orchestrator.platform.workflowdefinition.query.SearchWorkflowsQuery;
import com.orchestrator.platform.workflowdefinition.query.ValidateWorkflowQuery;

import java.util.Set;

public interface WorkflowCatalogUseCase {
    WorkflowDetailsDto getWorkflowDetails(GetWorkflowDetailsQuery query);

    SearchResultsDto searchWorkflows(SearchWorkflowsQuery query);

    void addTags(AddTagsCommand command);

    void removeTags(RemoveTagsCommand command);

    Set<String> searchTags(SearchTagsQuery query);

    ValidationReportDto validateWorkflow(ValidateWorkflowQuery query);

    String exportWorkflow(ExportWorkflowQuery query);

    WorkflowDetailsDto importWorkflow(ImportWorkflowCommand command);

    TemplateDto saveAsTemplate(SaveAsTemplateCommand command);

    WorkflowDetailsDto instantiateTemplate(InstantiateTemplateCommand command);
}