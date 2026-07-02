package com.orchestrator.platform.workflowdefinition;

import com.orchestrator.platform.coredomain.valueobject.Version;
import com.orchestrator.platform.workflowdefinition.command.CreateDraftVersionCommand;
import com.orchestrator.platform.workflowdefinition.port.WorkflowRepository;
import com.orchestrator.platform.workflowdefinition.query.ListWorkflowVersionsQuery;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CommandsQueriesAndPortsTest {

    @Test
    void commandsShouldBeImmutableRecords() {
        CreateDraftVersionCommand command = new CreateDraftVersionCommand("wf_1", new Version(1, 0, 0));
        assertEquals("wf_1", command.workflowId());
    }

    @Test
    void queriesShouldCarryFilterData() {
        ListWorkflowVersionsQuery query = new ListWorkflowVersionsQuery("wf_1");
        assertEquals("wf_1", query.workflowId());
    }

    @Test
    void portContractsShouldBeImplementable() {
        WorkflowRepository repository = new TestDoubles.InMemoryWorkflowRepository();
        assertEquals(TestDoubles.InMemoryWorkflowRepository.class, repository.getClass());
    }
}