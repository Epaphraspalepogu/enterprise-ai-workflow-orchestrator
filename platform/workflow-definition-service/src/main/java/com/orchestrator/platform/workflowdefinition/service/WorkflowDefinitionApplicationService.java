package com.orchestrator.platform.workflowdefinition.service;

import com.orchestrator.platform.common.model.ErrorCode;
import com.orchestrator.platform.coredomain.valueobject.UserId;
import com.orchestrator.platform.coredomain.valueobject.Version;
import com.orchestrator.platform.coredomain.valueobject.WorkflowId;
import com.orchestrator.platform.coredomain.valueobject.WorkspaceId;
import com.orchestrator.platform.coredomain.workflow.WorkflowAggregate;
import com.orchestrator.platform.coredomain.workflow.WorkflowVersion;
import com.orchestrator.platform.errors.NonRetryableException;
import com.orchestrator.platform.workflowdefinition.command.AddEdgeCommand;
import com.orchestrator.platform.workflowdefinition.command.AddNodeCommand;
import com.orchestrator.platform.workflowdefinition.command.AddTagsCommand;
import com.orchestrator.platform.workflowdefinition.command.ArchiveWorkflowCommand;
import com.orchestrator.platform.workflowdefinition.command.CloneWorkflowVersionCommand;
import com.orchestrator.platform.workflowdefinition.command.ConfigureNodeCommand;
import com.orchestrator.platform.workflowdefinition.command.CreateDraftVersionCommand;
import com.orchestrator.platform.workflowdefinition.command.CreateVariableCommand;
import com.orchestrator.platform.workflowdefinition.command.CreateWorkflowCommand;
import com.orchestrator.platform.workflowdefinition.command.DeleteVariableCommand;
import com.orchestrator.platform.workflowdefinition.command.DeleteWorkflowCommand;
import com.orchestrator.platform.workflowdefinition.command.DisableWorkflowCommand;
import com.orchestrator.platform.workflowdefinition.command.DuplicateWorkflowCommand;
import com.orchestrator.platform.workflowdefinition.command.EnableWorkflowCommand;
import com.orchestrator.platform.workflowdefinition.command.ImportWorkflowCommand;
import com.orchestrator.platform.workflowdefinition.command.InstantiateTemplateCommand;
import com.orchestrator.platform.workflowdefinition.command.MoveNodeCommand;
import com.orchestrator.platform.workflowdefinition.command.PublishWorkflowVersionCommand;
import com.orchestrator.platform.workflowdefinition.command.RemoveEdgeCommand;
import com.orchestrator.platform.workflowdefinition.command.RemoveNodeCommand;
import com.orchestrator.platform.workflowdefinition.command.RemoveTagsCommand;
import com.orchestrator.platform.workflowdefinition.command.RollbackWorkflowVersionCommand;
import com.orchestrator.platform.workflowdefinition.command.SaveAsTemplateCommand;
import com.orchestrator.platform.workflowdefinition.command.UpdateEdgeCommand;
import com.orchestrator.platform.workflowdefinition.command.UpdateNodeCommand;
import com.orchestrator.platform.workflowdefinition.command.UpdateVariableCommand;
import com.orchestrator.platform.workflowdefinition.command.UpdateWorkflowMetadataCommand;
import com.orchestrator.platform.workflowdefinition.dto.SearchResultsDto;
import com.orchestrator.platform.workflowdefinition.dto.TemplateDto;
import com.orchestrator.platform.workflowdefinition.dto.ValidationReportDto;
import com.orchestrator.platform.workflowdefinition.dto.VersionComparisonDto;
import com.orchestrator.platform.workflowdefinition.dto.VersionDetailsDto;
import com.orchestrator.platform.workflowdefinition.dto.WorkflowDetailsDto;
import com.orchestrator.platform.workflowdefinition.event.WorkflowDefinitionAppEvent;
import com.orchestrator.platform.workflowdefinition.mapper.WorkflowApplicationMapper;
import com.orchestrator.platform.workflowdefinition.policy.WorkflowPermission;
import com.orchestrator.platform.workflowdefinition.port.AuditRepository;
import com.orchestrator.platform.workflowdefinition.port.AuthorizationService;
import com.orchestrator.platform.workflowdefinition.port.Clock;
import com.orchestrator.platform.workflowdefinition.port.EventPublisher;
import com.orchestrator.platform.workflowdefinition.port.IdentityProvider;
import com.orchestrator.platform.workflowdefinition.port.SearchRepository;
import com.orchestrator.platform.workflowdefinition.port.TemplateRepository;
import com.orchestrator.platform.workflowdefinition.port.WorkflowDefinitionCodec;
import com.orchestrator.platform.workflowdefinition.port.WorkflowRepository;
import com.orchestrator.platform.workflowdefinition.port.WorkflowVersionRepository;
import com.orchestrator.platform.workflowdefinition.query.CompareWorkflowVersionsQuery;
import com.orchestrator.platform.workflowdefinition.query.ExportWorkflowQuery;
import com.orchestrator.platform.workflowdefinition.query.GetWorkflowDetailsQuery;
import com.orchestrator.platform.workflowdefinition.query.ListWorkflowVersionsQuery;
import com.orchestrator.platform.workflowdefinition.query.SearchTagsQuery;
import com.orchestrator.platform.workflowdefinition.query.SearchWorkflowsQuery;
import com.orchestrator.platform.workflowdefinition.query.ValidateWorkflowQuery;
import com.orchestrator.platform.workflowdefinition.usecase.WorkflowCatalogUseCase;
import com.orchestrator.platform.workflowdefinition.usecase.WorkflowLifecycleUseCase;
import com.orchestrator.platform.workflowdefinition.usecase.WorkflowStructureUseCase;
import com.orchestrator.platform.workflowdefinition.usecase.WorkflowVersionUseCase;
import com.orchestrator.platform.workflowdefinition.validator.WorkflowValidationPipeline;

import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.Set;

public final class WorkflowDefinitionApplicationService implements
        WorkflowLifecycleUseCase,
        WorkflowVersionUseCase,
        WorkflowStructureUseCase,
        WorkflowCatalogUseCase {

    private final WorkflowRepository workflowRepository;
    private final WorkflowVersionRepository workflowVersionRepository;
    private final TemplateRepository templateRepository;
    private final SearchRepository searchRepository;
    private final AuditRepository auditRepository;
    private final EventPublisher eventPublisher;
    private final Clock clock;
    private final IdentityProvider identityProvider;
    private final AuthorizationService authorizationService;
    private final WorkflowDefinitionCodec workflowDefinitionCodec;
    private final WorkflowValidationPipeline validationPipeline;
    private final WorkflowApplicationMapper mapper;

    public WorkflowDefinitionApplicationService(WorkflowRepository workflowRepository,
                                                WorkflowVersionRepository workflowVersionRepository,
                                                TemplateRepository templateRepository,
                                                SearchRepository searchRepository,
                                                AuditRepository auditRepository,
                                                EventPublisher eventPublisher,
                                                Clock clock,
                                                IdentityProvider identityProvider,
                                                AuthorizationService authorizationService,
                                                WorkflowDefinitionCodec workflowDefinitionCodec,
                                                WorkflowValidationPipeline validationPipeline,
                                                WorkflowApplicationMapper mapper) {
        this.workflowRepository = workflowRepository;
        this.workflowVersionRepository = workflowVersionRepository;
        this.templateRepository = templateRepository;
        this.searchRepository = searchRepository;
        this.auditRepository = auditRepository;
        this.eventPublisher = eventPublisher;
        this.clock = clock;
        this.identityProvider = identityProvider;
        this.authorizationService = authorizationService;
        this.workflowDefinitionCodec = workflowDefinitionCodec;
        this.validationPipeline = validationPipeline;
        this.mapper = mapper;
    }

    @Override
    public WorkflowDetailsDto createWorkflow(CreateWorkflowCommand command) {
        String actor = identityProvider.currentUserId();
        authorize(actor, command.workspaceId(), WorkflowPermission.WRITE);
        Instant now = clock.now();
        WorkflowAggregate workflowAggregate = new WorkflowAggregate(
                new WorkflowId(command.workflowId()),
                new WorkspaceId(command.workspaceId()),
                command.name(),
                command.description(),
                command.trigger(),
                command.nodes(),
                command.edges(),
                new UserId(actor),
                new UserId(actor),
                now
        );
        WorkflowAggregate saved = workflowRepository.save(workflowAggregate);
        audit("WORKFLOW_CREATED", saved.workflowId().value(), actor, Map.of("workspaceId", saved.workspaceId().value()));
        publish("workflow.created", saved.workflowId().value(), actor, Map.of("workspaceId", saved.workspaceId().value()));
        return mapper.toDetails(saved);
    }

    @Override
    public WorkflowDetailsDto updateWorkflowMetadata(UpdateWorkflowMetadataCommand command) {
        WorkflowAggregate workflow = requireWorkflow(command.workflowId());
        String actor = identityProvider.currentUserId();
        authorize(actor, workflow.workspaceId().value(), WorkflowPermission.WRITE);
        workflow.updateMetadata(command.name(), command.description(), command.metadata(), new UserId(actor), clock.now());
        WorkflowAggregate saved = workflowRepository.save(workflow);
        audit("WORKFLOW_UPDATED", saved.workflowId().value(), actor, Map.of("type", "metadata"));
        publish("workflow.updated", saved.workflowId().value(), actor, Map.of("type", "metadata"));
        return mapper.toDetails(saved);
    }

    @Override
    public void deleteWorkflow(DeleteWorkflowCommand command) {
        WorkflowAggregate workflow = requireWorkflow(command.workflowId());
        String actor = identityProvider.currentUserId();
        authorize(actor, workflow.workspaceId().value(), WorkflowPermission.DELETE);
        workflow.delete(new UserId(actor), clock.now());
        workflowRepository.save(workflow);
        workflowRepository.deleteById(workflow.workflowId());
        audit("WORKFLOW_DELETED", workflow.workflowId().value(), actor, Map.of());
        publish("workflow.deleted", workflow.workflowId().value(), actor, Map.of());
    }

    @Override
    public WorkflowDetailsDto duplicateWorkflow(DuplicateWorkflowCommand command) {
        WorkflowAggregate source = requireWorkflow(command.workflowId());
        String actor = identityProvider.currentUserId();
        authorize(actor, source.workspaceId().value(), WorkflowPermission.WRITE);
        WorkflowAggregate duplicated = source.duplicate(new WorkflowId(command.duplicatedWorkflowId()), new UserId(actor), clock.now());
        WorkflowAggregate saved = workflowRepository.save(duplicated);
        audit("WORKFLOW_DUPLICATED", saved.workflowId().value(), actor, Map.of("sourceWorkflowId", source.workflowId().value()));
        publish("workflow.created", saved.workflowId().value(), actor, Map.of("duplicatedFrom", source.workflowId().value()));
        return mapper.toDetails(saved);
    }

    @Override
    public void archiveWorkflow(ArchiveWorkflowCommand command) {
        WorkflowAggregate workflow = requireWorkflow(command.workflowId());
        String actor = identityProvider.currentUserId();
        authorize(actor, workflow.workspaceId().value(), WorkflowPermission.ARCHIVE);
        workflow.archive(new UserId(actor), clock.now());
        workflowRepository.save(workflow);
        audit("WORKFLOW_ARCHIVED", workflow.workflowId().value(), actor, Map.of());
        publish("workflow.archived", workflow.workflowId().value(), actor, Map.of());
    }

    @Override
    public void enableWorkflow(EnableWorkflowCommand command) {
        WorkflowAggregate workflow = requireWorkflow(command.workflowId());
        String actor = identityProvider.currentUserId();
        authorize(actor, workflow.workspaceId().value(), WorkflowPermission.WRITE);
        workflow.enable(new UserId(actor), clock.now());
        workflowRepository.save(workflow);
        audit("WORKFLOW_ENABLED", workflow.workflowId().value(), actor, Map.of());
    }

    @Override
    public void disableWorkflow(DisableWorkflowCommand command) {
        WorkflowAggregate workflow = requireWorkflow(command.workflowId());
        String actor = identityProvider.currentUserId();
        authorize(actor, workflow.workspaceId().value(), WorkflowPermission.WRITE);
        workflow.disable(new UserId(actor), clock.now());
        workflowRepository.save(workflow);
        audit("WORKFLOW_DISABLED", workflow.workflowId().value(), actor, Map.of());
    }

    @Override
    public VersionDetailsDto createDraft(CreateDraftVersionCommand command) {
        WorkflowAggregate workflow = requireWorkflow(command.workflowId());
        String actor = identityProvider.currentUserId();
        authorize(actor, workflow.workspaceId().value(), WorkflowPermission.WRITE);
        workflow.createVersion(command.version(), new UserId(actor), clock.now());
        workflowRepository.save(workflow);
        WorkflowVersion version = workflow.getVersion(command.version());
        workflowVersionRepository.saveVersion(workflow.workflowId(), version);
        audit("WORKFLOW_VERSION_CREATED", workflow.workflowId().value(), actor, Map.of("version", command.version().toString()));
        publish("workflow.version.created", workflow.workflowId().value(), actor, Map.of("version", command.version().toString()));
        return mapper.toVersionDetails(version);
    }

    @Override
    public VersionDetailsDto publishVersion(PublishWorkflowVersionCommand command) {
        WorkflowAggregate workflow = requireWorkflow(command.workflowId());
        String actor = identityProvider.currentUserId();
        authorize(actor, workflow.workspaceId().value(), WorkflowPermission.PUBLISH);
        workflow.publish(command.version(), new UserId(actor), clock.now());
        workflowRepository.save(workflow);
        WorkflowVersion version = workflow.getVersion(command.version());
        workflowVersionRepository.saveVersion(workflow.workflowId(), version);
        audit("WORKFLOW_VERSION_PUBLISHED", workflow.workflowId().value(), actor, Map.of("version", command.version().toString()));
        publish("workflow.version.published", workflow.workflowId().value(), actor, Map.of("version", command.version().toString()));
        return mapper.toVersionDetails(version);
    }

    @Override
    public VersionDetailsDto rollbackVersion(RollbackWorkflowVersionCommand command) {
        WorkflowAggregate workflow = requireWorkflow(command.workflowId());
        String actor = identityProvider.currentUserId();
        authorize(actor, workflow.workspaceId().value(), WorkflowPermission.PUBLISH);
        workflow.rollbackToVersion(command.version(), new UserId(actor), clock.now());
        workflowRepository.save(workflow);
        WorkflowVersion version = workflow.getVersion(command.version());
        workflowVersionRepository.saveVersion(workflow.workflowId(), version);
        audit("WORKFLOW_VERSION_ROLLED_BACK", workflow.workflowId().value(), actor, Map.of("version", command.version().toString()));
        publish("workflow.version.rolledback", workflow.workflowId().value(), actor, Map.of("version", command.version().toString()));
        return mapper.toVersionDetails(version);
    }

    @Override
    public VersionDetailsDto cloneVersion(CloneWorkflowVersionCommand command) {
        WorkflowAggregate workflow = requireWorkflow(command.workflowId());
        String actor = identityProvider.currentUserId();
        authorize(actor, workflow.workspaceId().value(), WorkflowPermission.WRITE);
        WorkflowVersion cloned = workflow.cloneVersion(command.sourceVersion(), command.targetVersion(), new UserId(actor), clock.now());
        workflowRepository.save(workflow);
        workflowVersionRepository.saveVersion(workflow.workflowId(), cloned);
        return mapper.toVersionDetails(cloned);
    }

    @Override
    public VersionComparisonDto compareVersions(CompareWorkflowVersionsQuery query) {
        WorkflowAggregate workflow = requireWorkflow(query.workflowId());
        String actor = identityProvider.currentUserId();
        authorize(actor, workflow.workspaceId().value(), WorkflowPermission.READ);
        WorkflowVersion left = workflow.getVersion(query.left());
        WorkflowVersion right = workflow.getVersion(query.right());
        return new VersionComparisonDto(
                query.left(),
                query.right(),
                left.nodes().size(),
                right.nodes().size(),
                left.edges().size(),
                right.edges().size(),
                List.of("Comparison includes node and edge totals")
        );
    }

    @Override
    public List<VersionDetailsDto> listVersions(ListWorkflowVersionsQuery query) {
        WorkflowAggregate workflow = requireWorkflow(query.workflowId());
        String actor = identityProvider.currentUserId();
        authorize(actor, workflow.workspaceId().value(), WorkflowPermission.READ);
        return workflowVersionRepository.listVersions(workflow.workflowId()).stream().map(mapper::toVersionDetails).toList();
    }

    @Override
    public void addNode(AddNodeCommand command) {
        WorkflowAggregate workflow = requireWorkflow(command.workflowId());
        String actor = identityProvider.currentUserId();
        authorize(actor, workflow.workspaceId().value(), WorkflowPermission.WRITE);
        workflow.addNode(command.node(), new UserId(actor), clock.now());
        workflowRepository.save(workflow);
        audit("WORKFLOW_NODE_ADDED", workflow.workflowId().value(), actor, Map.of("nodeId", command.node().nodeId().value()));
    }

    @Override
    public void removeNode(RemoveNodeCommand command) {
        WorkflowAggregate workflow = requireWorkflow(command.workflowId());
        String actor = identityProvider.currentUserId();
        authorize(actor, workflow.workspaceId().value(), WorkflowPermission.WRITE);
        workflow.removeNode(command.nodeId(), new UserId(actor), clock.now());
        workflowRepository.save(workflow);
        audit("WORKFLOW_NODE_REMOVED", workflow.workflowId().value(), actor, Map.of("nodeId", command.nodeId().value()));
    }

    @Override
    public void updateNode(UpdateNodeCommand command) {
        WorkflowAggregate workflow = requireWorkflow(command.workflowId());
        String actor = identityProvider.currentUserId();
        authorize(actor, workflow.workspaceId().value(), WorkflowPermission.WRITE);
        workflow.updateNode(command.node(), new UserId(actor), clock.now());
        workflowRepository.save(workflow);
        audit("WORKFLOW_NODE_UPDATED", workflow.workflowId().value(), actor, Map.of("nodeId", command.node().nodeId().value()));
    }

    @Override
    public void moveNode(MoveNodeCommand command) {
        WorkflowAggregate workflow = requireWorkflow(command.workflowId());
        String actor = identityProvider.currentUserId();
        authorize(actor, workflow.workspaceId().value(), WorkflowPermission.WRITE);
        workflow.moveNode(command.nodeId(), command.targetIndex(), new UserId(actor), clock.now());
        workflowRepository.save(workflow);
        audit("WORKFLOW_NODE_MOVED", workflow.workflowId().value(), actor, Map.of("nodeId", command.nodeId().value(), "index", command.targetIndex()));
    }

    @Override
    public void configureNode(ConfigureNodeCommand command) {
        WorkflowAggregate workflow = requireWorkflow(command.workflowId());
        String actor = identityProvider.currentUserId();
        authorize(actor, workflow.workspaceId().value(), WorkflowPermission.WRITE);
        workflow.configureNode(command.nodeId(), command.configuration(), new UserId(actor), clock.now());
        workflowRepository.save(workflow);
        audit("WORKFLOW_NODE_CONFIGURED", workflow.workflowId().value(), actor, Map.of("nodeId", command.nodeId().value()));
    }

    @Override
    public ValidationReportDto validateNode(String workflowId) {
        return validateWorkflow(new ValidateWorkflowQuery(workflowId));
    }

    @Override
    public void addEdge(AddEdgeCommand command) {
        WorkflowAggregate workflow = requireWorkflow(command.workflowId());
        String actor = identityProvider.currentUserId();
        authorize(actor, workflow.workspaceId().value(), WorkflowPermission.WRITE);
        workflow.addEdge(command.edge(), new UserId(actor), clock.now());
        workflowRepository.save(workflow);
        audit("WORKFLOW_EDGE_ADDED", workflow.workflowId().value(), actor, Map.of("from", command.edge().from().value(), "to", command.edge().to().value()));
    }

    @Override
    public void removeEdge(RemoveEdgeCommand command) {
        WorkflowAggregate workflow = requireWorkflow(command.workflowId());
        String actor = identityProvider.currentUserId();
        authorize(actor, workflow.workspaceId().value(), WorkflowPermission.WRITE);
        workflow.removeEdge(command.from(), command.to(), new UserId(actor), clock.now());
        workflowRepository.save(workflow);
        audit("WORKFLOW_EDGE_REMOVED", workflow.workflowId().value(), actor, Map.of("from", command.from().value(), "to", command.to().value()));
    }

    @Override
    public void updateEdge(UpdateEdgeCommand command) {
        WorkflowAggregate workflow = requireWorkflow(command.workflowId());
        String actor = identityProvider.currentUserId();
        authorize(actor, workflow.workspaceId().value(), WorkflowPermission.WRITE);
        workflow.updateEdge(command.edge(), new UserId(actor), clock.now());
        workflowRepository.save(workflow);
        audit("WORKFLOW_EDGE_UPDATED", workflow.workflowId().value(), actor, Map.of("from", command.edge().from().value(), "to", command.edge().to().value()));
    }

    @Override
    public ValidationReportDto validateConnections(String workflowId) {
        return validateWorkflow(new ValidateWorkflowQuery(workflowId));
    }

    @Override
    public void createVariable(CreateVariableCommand command) {
        WorkflowAggregate workflow = requireWorkflow(command.workflowId());
        String actor = identityProvider.currentUserId();
        authorize(actor, workflow.workspaceId().value(), WorkflowPermission.WRITE);
        workflow.createVariable(command.variable(), new UserId(actor), clock.now());
        workflowRepository.save(workflow);
        audit("WORKFLOW_VARIABLE_CREATED", workflow.workflowId().value(), actor, Map.of("name", command.variable().name()));
    }

    @Override
    public void deleteVariable(DeleteVariableCommand command) {
        WorkflowAggregate workflow = requireWorkflow(command.workflowId());
        String actor = identityProvider.currentUserId();
        authorize(actor, workflow.workspaceId().value(), WorkflowPermission.WRITE);
        workflow.deleteVariable(command.variableName(), new UserId(actor), clock.now());
        workflowRepository.save(workflow);
        audit("WORKFLOW_VARIABLE_DELETED", workflow.workflowId().value(), actor, Map.of("name", command.variableName()));
    }

    @Override
    public void updateVariable(UpdateVariableCommand command) {
        WorkflowAggregate workflow = requireWorkflow(command.workflowId());
        String actor = identityProvider.currentUserId();
        authorize(actor, workflow.workspaceId().value(), WorkflowPermission.WRITE);
        workflow.updateVariable(command.variable(), new UserId(actor), clock.now());
        workflowRepository.save(workflow);
        audit("WORKFLOW_VARIABLE_UPDATED", workflow.workflowId().value(), actor, Map.of("name", command.variable().name()));
    }

    @Override
    public WorkflowDetailsDto getWorkflowDetails(GetWorkflowDetailsQuery query) {
        WorkflowAggregate workflow = requireWorkflow(query.workflowId());
        String actor = identityProvider.currentUserId();
        authorize(actor, workflow.workspaceId().value(), WorkflowPermission.READ);
        return mapper.toDetails(workflow);
    }

    @Override
    public SearchResultsDto searchWorkflows(SearchWorkflowsQuery query) {
        String actor = identityProvider.currentUserId();
        if (query.workspaceId() != null) {
            authorize(actor, query.workspaceId(), WorkflowPermission.READ);
        }
        return searchRepository.search(query);
    }

    @Override
    public void addTags(AddTagsCommand command) {
        WorkflowAggregate workflow = requireWorkflow(command.workflowId());
        String actor = identityProvider.currentUserId();
        authorize(actor, workflow.workspaceId().value(), WorkflowPermission.WRITE);
        workflow.addTags(command.tags(), new UserId(actor), clock.now());
        workflowRepository.save(workflow);
        audit("WORKFLOW_TAGS_ADDED", workflow.workflowId().value(), actor, Map.of("tags", command.tags()));
    }

    @Override
    public void removeTags(RemoveTagsCommand command) {
        WorkflowAggregate workflow = requireWorkflow(command.workflowId());
        String actor = identityProvider.currentUserId();
        authorize(actor, workflow.workspaceId().value(), WorkflowPermission.WRITE);
        workflow.removeTags(command.tags(), new UserId(actor), clock.now());
        workflowRepository.save(workflow);
        audit("WORKFLOW_TAGS_REMOVED", workflow.workflowId().value(), actor, Map.of("tags", command.tags()));
    }

    @Override
    public Set<String> searchTags(SearchTagsQuery query) {
        WorkflowAggregate workflow = requireWorkflow(query.workflowId());
        String actor = identityProvider.currentUserId();
        authorize(actor, workflow.workspaceId().value(), WorkflowPermission.READ);
        return workflow.searchTags(query.prefix());
    }

    @Override
    public ValidationReportDto validateWorkflow(ValidateWorkflowQuery query) {
        WorkflowAggregate workflow = requireWorkflow(query.workflowId());
        String actor = identityProvider.currentUserId();
        authorize(actor, workflow.workspaceId().value(), WorkflowPermission.READ);
        return validationPipeline.validate(workflow);
    }

    @Override
    public String exportWorkflow(ExportWorkflowQuery query) {
        WorkflowDetailsDto details = getWorkflowDetails(new GetWorkflowDetailsQuery(query.workflowId()));
        return workflowDefinitionCodec.exportDefinition(details, query.format());
    }

    @Override
    public WorkflowDetailsDto importWorkflow(ImportWorkflowCommand command) {
        WorkflowDetailsDto imported = workflowDefinitionCodec.importDefinition(command.content(), command.format());
        return createWorkflow(new CreateWorkflowCommand(
                imported.workflowId(),
                imported.workspaceId(),
                imported.name(),
                imported.description(),
                imported.trigger(),
                imported.nodes(),
                imported.edges()
        ));
    }

    @Override
    public TemplateDto saveAsTemplate(SaveAsTemplateCommand command) {
        WorkflowDetailsDto source = getWorkflowDetails(new GetWorkflowDetailsQuery(command.workflowId()));
        String actor = identityProvider.currentUserId();
        authorize(actor, source.workspaceId(), WorkflowPermission.WRITE);
        TemplateDto template = new TemplateDto(
                command.templateId(),
                source.workflowId(),
                source.name(),
                command.category(),
                command.favorite(),
                command.shared(),
                source.tags(),
                clock.now(),
                source
        );
        TemplateDto saved = templateRepository.save(template);
        audit("WORKFLOW_TEMPLATE_CREATED", source.workflowId(), actor, Map.of("templateId", saved.templateId()));
        publish("workflow.template.created", source.workflowId(), actor, Map.of("templateId", saved.templateId()));
        return saved;
    }

    @Override
    public WorkflowDetailsDto instantiateTemplate(InstantiateTemplateCommand command) {
        TemplateDto template = templateRepository.findById(command.templateId())
                .orElseThrow(() -> new NonRetryableException(ErrorCode.NOT_FOUND, "template not found", Map.of("templateId", command.templateId())));
        WorkflowDetailsDto created = createWorkflow(new CreateWorkflowCommand(
                command.workflowId(),
                command.workspaceId(),
                template.name(),
                template.source().description(),
                template.source().trigger(),
                template.source().nodes(),
                template.source().edges()
        ));
        return created;
    }

    private WorkflowAggregate requireWorkflow(String workflowId) {
        return workflowRepository.findById(new WorkflowId(workflowId))
                .orElseThrow(() -> new NonRetryableException(ErrorCode.NOT_FOUND, "workflow not found", Map.of("workflowId", workflowId)));
    }

    private void authorize(String actor, String workspaceId, WorkflowPermission permission) {
        if (!authorizationService.hasPermission(actor, workspaceId, permission)) {
            throw new NonRetryableException(ErrorCode.AUTHORIZATION_ERROR,
                    "permission denied",
                    Map.of("workspaceId", workspaceId, "permission", permission.name()));
        }
    }

    private void publish(String eventName, String workflowId, String actor, Map<String, Object> payload) {
        eventPublisher.publish(new WorkflowDefinitionAppEvent(eventName, workflowId, actor, clock.now(), payload));
    }

    private void audit(String action, String workflowId, String actor, Map<String, Object> metadata) {
        auditRepository.append(new AuditRepository.AuditEntry(action, workflowId, actor, clock.now(), metadata));
    }
}