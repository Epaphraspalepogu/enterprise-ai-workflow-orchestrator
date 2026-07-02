package com.orchestrator.platform.workflowdefinition;

import com.orchestrator.platform.coredomain.valueobject.Expression;
import com.orchestrator.platform.coredomain.valueobject.NodeId;
import com.orchestrator.platform.coredomain.valueobject.NodeType;
import com.orchestrator.platform.coredomain.valueobject.TriggerType;
import com.orchestrator.platform.coredomain.valueobject.Version;
import com.orchestrator.platform.coredomain.workflow.WorkflowEdge;
import com.orchestrator.platform.coredomain.workflow.WorkflowNode;
import com.orchestrator.platform.coredomain.workflow.WorkflowNodeConfiguration;
import com.orchestrator.platform.coredomain.workflow.WorkflowTrigger;
import com.orchestrator.platform.errors.NonRetryableException;
import com.orchestrator.platform.workflowdefinition.command.CreateDraftVersionCommand;
import com.orchestrator.platform.workflowdefinition.command.CreateWorkflowCommand;
import com.orchestrator.platform.workflowdefinition.command.PublishWorkflowVersionCommand;
import com.orchestrator.platform.workflowdefinition.command.UpdateWorkflowMetadataCommand;
import com.orchestrator.platform.workflowdefinition.dto.TemplateDto;
import com.orchestrator.platform.workflowdefinition.dto.ValidationReportDto;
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
import com.orchestrator.platform.workflowdefinition.query.ValidateWorkflowQuery;
import com.orchestrator.platform.workflowdefinition.service.WorkflowDefinitionApplicationService;
import com.orchestrator.platform.workflowdefinition.validator.WorkflowValidationPipeline;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.atLeastOnce;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class WorkflowDefinitionApplicationServiceTest {

    @Test
    void createWorkflowShouldPersistAndAuditAndPublish() {
        TestDoubles.InMemoryWorkflowRepository workflowRepository = new TestDoubles.InMemoryWorkflowRepository();
        TestDoubles.InMemoryVersionRepository versionRepository = new TestDoubles.InMemoryVersionRepository();
        TemplateRepository templateRepository = mock(TemplateRepository.class);
        SearchRepository searchRepository = mock(SearchRepository.class);
        AuditRepository auditRepository = mock(AuditRepository.class);
        EventPublisher eventPublisher = mock(EventPublisher.class);
        Clock clock = () -> Instant.parse("2026-07-02T00:00:00Z");
        IdentityProvider identityProvider = () -> "user_1";
        AuthorizationService authorizationService = (userId, workspaceId, permission) -> true;
        WorkflowDefinitionCodec codec = mock(WorkflowDefinitionCodec.class);

        WorkflowDefinitionApplicationService service = new WorkflowDefinitionApplicationService(
                workflowRepository,
                versionRepository,
                templateRepository,
                searchRepository,
                auditRepository,
                eventPublisher,
                clock,
                identityProvider,
                authorizationService,
                codec,
                new WorkflowValidationPipeline(),
                WorkflowApplicationMapper.INSTANCE
        );

        WorkflowNode start = new WorkflowNode(new NodeId("start"), NodeType.START, "Start",
                new WorkflowNodeConfiguration.StartNodeConfiguration());
        WorkflowNode end = new WorkflowNode(new NodeId("end"), NodeType.END, "End",
                new WorkflowNodeConfiguration.EndNodeConfiguration());
        WorkflowEdge edge = new WorkflowEdge(start.nodeId(), end.nodeId(), new Expression("true"), "next", 0);

        service.createWorkflow(new CreateWorkflowCommand(
                "wf_100",
                "ws_100",
                "Workflow",
                "Description",
                new WorkflowTrigger(TriggerType.MANUAL, new Expression("true")),
                List.of(start, end),
                List.of(edge)
        ));

        verify(auditRepository).append(any());
        verify(eventPublisher).publish(any());
    }

    @Test
    void shouldEnforceAuthorization() {
        TestDoubles.InMemoryWorkflowRepository workflowRepository = new TestDoubles.InMemoryWorkflowRepository();
        WorkflowDefinitionApplicationService service = new WorkflowDefinitionApplicationService(
                workflowRepository,
                new TestDoubles.InMemoryVersionRepository(),
                mock(TemplateRepository.class),
                mock(SearchRepository.class),
                mock(AuditRepository.class),
                mock(EventPublisher.class),
                Instant::now,
                () -> "user_1",
                (userId, workspaceId, permission) -> permission == WorkflowPermission.READ,
                mock(WorkflowDefinitionCodec.class),
                new WorkflowValidationPipeline(),
                WorkflowApplicationMapper.INSTANCE
        );

        WorkflowNode start = new WorkflowNode(new NodeId("start"), NodeType.START, "Start",
                new WorkflowNodeConfiguration.StartNodeConfiguration());
        WorkflowNode end = new WorkflowNode(new NodeId("end"), NodeType.END, "End",
                new WorkflowNodeConfiguration.EndNodeConfiguration());

        assertThrows(NonRetryableException.class, () -> service.createWorkflow(new CreateWorkflowCommand(
                "wf_noauth",
                "ws_noauth",
                "Workflow",
                "Description",
                new WorkflowTrigger(TriggerType.MANUAL, new Expression("true")),
                List.of(start, end),
                List.of(new WorkflowEdge(start.nodeId(), end.nodeId(), new Expression("true"), "next", 0))
        )));
    }

    @Test
    void workflowVersionUseCaseShouldCreateAndPublishVersion() {
        TestDoubles.InMemoryWorkflowRepository workflowRepository = new TestDoubles.InMemoryWorkflowRepository();
        TestDoubles.InMemoryVersionRepository versionRepository = new TestDoubles.InMemoryVersionRepository();
        WorkflowDefinitionApplicationService service = new WorkflowDefinitionApplicationService(
                workflowRepository,
                versionRepository,
                mock(TemplateRepository.class),
                mock(SearchRepository.class),
                mock(AuditRepository.class),
                mock(EventPublisher.class),
                Instant::now,
                () -> "user_1",
                (userId, workspaceId, permission) -> true,
                mock(WorkflowDefinitionCodec.class),
                new WorkflowValidationPipeline(),
                WorkflowApplicationMapper.INSTANCE
        );

        WorkflowNode start = new WorkflowNode(new NodeId("start"), NodeType.START, "Start",
                new WorkflowNodeConfiguration.StartNodeConfiguration());
        WorkflowNode end = new WorkflowNode(new NodeId("end"), NodeType.END, "End",
                new WorkflowNodeConfiguration.EndNodeConfiguration());

        service.createWorkflow(new CreateWorkflowCommand(
                "wf_ver",
                "ws_ver",
                "Workflow",
                "Description",
                new WorkflowTrigger(TriggerType.MANUAL, new Expression("true")),
                List.of(start, end),
                List.of(new WorkflowEdge(start.nodeId(), end.nodeId(), new Expression("true"), "next", 0))
        ));

        service.createDraft(new CreateDraftVersionCommand("wf_ver", new Version(1, 0, 0)));
        var published = service.publishVersion(new PublishWorkflowVersionCommand("wf_ver", new Version(1, 0, 0)));

        assertEquals("PUBLISHED", published.status().name());
    }

    @Test
    void validateWorkflowShouldReturnDetailedReport() {
        TestDoubles.InMemoryWorkflowRepository workflowRepository = new TestDoubles.InMemoryWorkflowRepository();
        WorkflowDefinitionApplicationService service = new WorkflowDefinitionApplicationService(
                workflowRepository,
                new TestDoubles.InMemoryVersionRepository(),
                mock(TemplateRepository.class),
                mock(SearchRepository.class),
                mock(AuditRepository.class),
                mock(EventPublisher.class),
                Instant::now,
                () -> "user_1",
                (userId, workspaceId, permission) -> true,
                mock(WorkflowDefinitionCodec.class),
                new WorkflowValidationPipeline(),
                WorkflowApplicationMapper.INSTANCE
        );

        WorkflowNode start = new WorkflowNode(new NodeId("start"), NodeType.START, "Start",
                new WorkflowNodeConfiguration.StartNodeConfiguration());
        WorkflowNode end = new WorkflowNode(new NodeId("end"), NodeType.END, "End",
                new WorkflowNodeConfiguration.EndNodeConfiguration());

        service.createWorkflow(new CreateWorkflowCommand(
                "wf_validate",
                "ws_validate",
                "Workflow",
                "Description",
                new WorkflowTrigger(TriggerType.MANUAL, new Expression("true")),
                List.of(start, end),
                List.of(new WorkflowEdge(start.nodeId(), end.nodeId(), new Expression("true"), "next", 0))
        ));

        ValidationReportDto report = service.validateWorkflow(new ValidateWorkflowQuery("wf_validate"));
        assertEquals(true, report.valid());
    }

    @Test
    void updateWorkflowMetadataShouldEmitAudit() {
        TestDoubles.InMemoryWorkflowRepository workflowRepository = new TestDoubles.InMemoryWorkflowRepository();
        AuditRepository auditRepository = mock(AuditRepository.class);
        WorkflowDefinitionApplicationService service = new WorkflowDefinitionApplicationService(
                workflowRepository,
                new TestDoubles.InMemoryVersionRepository(),
                mock(TemplateRepository.class),
                mock(SearchRepository.class),
                auditRepository,
                mock(EventPublisher.class),
                Instant::now,
                () -> "user_1",
                (userId, workspaceId, permission) -> true,
                mock(WorkflowDefinitionCodec.class),
                new WorkflowValidationPipeline(),
                WorkflowApplicationMapper.INSTANCE
        );

        WorkflowNode start = new WorkflowNode(new NodeId("start"), NodeType.START, "Start",
                new WorkflowNodeConfiguration.StartNodeConfiguration());
        WorkflowNode end = new WorkflowNode(new NodeId("end"), NodeType.END, "End",
                new WorkflowNodeConfiguration.EndNodeConfiguration());
        service.createWorkflow(new CreateWorkflowCommand(
                "wf_meta",
                "ws_meta",
                "Workflow",
                "Description",
                new WorkflowTrigger(TriggerType.MANUAL, new Expression("true")),
                List.of(start, end),
                List.of(new WorkflowEdge(start.nodeId(), end.nodeId(), new Expression("true"), "next", 0))
        ));

        service.updateWorkflowMetadata(new UpdateWorkflowMetadataCommand("wf_meta", "Renamed", "Updated", Map.of("team", "platform")));
        ArgumentCaptor<AuditRepository.AuditEntry> captor = ArgumentCaptor.forClass(AuditRepository.AuditEntry.class);
                verify(auditRepository, atLeastOnce()).append(captor.capture());
                assertEquals(true, captor.getAllValues().stream().anyMatch(entry -> "WORKFLOW_UPDATED".equals(entry.action())));
    }
}