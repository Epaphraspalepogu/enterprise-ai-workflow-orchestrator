package com.orchestrator.platform.coredomain;

import com.orchestrator.platform.coredomain.agent.AgentAggregate;
import com.orchestrator.platform.coredomain.agent.AgentLifecycleState;
import com.orchestrator.platform.coredomain.tool.ToolAggregate;
import com.orchestrator.platform.coredomain.tool.ToolLifecycleState;
import com.orchestrator.platform.coredomain.tool.ToolType;
import com.orchestrator.platform.coredomain.valueobject.AgentId;
import com.orchestrator.platform.coredomain.valueobject.JsonSchema;
import com.orchestrator.platform.coredomain.valueobject.ModelIdentifier;
import com.orchestrator.platform.coredomain.valueobject.PromptId;
import com.orchestrator.platform.coredomain.valueobject.PromptReference;
import com.orchestrator.platform.coredomain.valueobject.ToolId;
import com.orchestrator.platform.coredomain.valueobject.UserId;
import com.orchestrator.platform.coredomain.valueobject.Version;
import com.orchestrator.platform.coredomain.valueobject.WorkspaceId;
import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;

class AgentAndToolAggregateTest {

    @Test
    void agentShouldMoveToPublished() {
        AgentAggregate agent = new AgentAggregate(
                new AgentId("agent_1"),
                new WorkspaceId("ws_1"),
                "Approver Agent",
                "Handles approvals",
                new PromptReference(new PromptId("prompt_1"), new Version(1, 0, 0)),
                Set.of("analyze", "approve"),
                new JsonSchema("{}"),
                new JsonSchema("{}"),
                Set.of(),
                Set.of(new ModelIdentifier("openai", "gpt-5")),
                new Version(1, 0, 0),
                new UserId("creator"),
                Instant.now()
        );

        agent.approve();
        agent.publish();

        assertEquals(AgentLifecycleState.PUBLISHED, agent.lifecycleState());
    }

    @Test
    void toolShouldMoveToPublished() {
        ToolAggregate tool = new ToolAggregate(
                new ToolId("tool_1"),
                new WorkspaceId("ws_1"),
                ToolType.REST,
                "REST Tool",
                "Call external API",
                new JsonSchema("{}"),
                new JsonSchema("{}"),
                Map.of("timeout", "30s"),
                null,
                new Version(1, 0, 0),
                new UserId("creator"),
                Instant.now()
        );

        tool.approve();
        tool.publish();

        assertEquals(ToolLifecycleState.PUBLISHED, tool.lifecycleState());
    }
}