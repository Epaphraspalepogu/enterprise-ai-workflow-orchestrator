package com.orchestrator.platform.knowledgememoryruntime;

import com.orchestrator.platform.agentruntime.memory.MemoryQuery;
import com.orchestrator.platform.agentruntime.memory.MemoryResult;
import com.orchestrator.platform.agentruntime.memory.MemoryType;
import com.orchestrator.platform.agentruntime.memory.MemoryUpdate;
import com.orchestrator.platform.knowledgememoryruntime.context.RuntimeContext;
import com.orchestrator.platform.knowledgememoryruntime.domain.model.MemoryContext;
import com.orchestrator.platform.knowledgememoryruntime.domain.model.MemoryEntry;
import com.orchestrator.platform.knowledgememoryruntime.domain.model.MemoryKind;
import com.orchestrator.platform.knowledgememoryruntime.domain.model.MemoryStatus;
import com.orchestrator.platform.knowledgememoryruntime.domain.model.RetrievalContext;
import com.orchestrator.platform.knowledgememoryruntime.integration.agent.AgentContextBuilderBridge;
import com.orchestrator.platform.knowledgememoryruntime.integration.agent.AgentMemoryProviderBridge;
import com.orchestrator.platform.knowledgememoryruntime.memory.MemoryProvider;
import com.orchestrator.platform.knowledgememoryruntime.memory.MemoryRequest;
import com.orchestrator.platform.knowledgememoryruntime.memory.MemoryResponse;
import com.orchestrator.platform.knowledgememoryruntime.memory.MemoryUpdateRequest;
import com.orchestrator.platform.knowledgememoryruntime.runtime.KnowledgeMemoryRuntime;
import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;

class AgentIntegrationTest {

    @Test
    void shouldBridgeAgentMemoryProviderAndContextBuilder() {
        MemoryProvider memoryProvider = new MemoryProvider() {
            @Override
            public MemoryResponse retrieve(MemoryRequest request) {
                return new MemoryResponse(List.of(new MemoryEntry("e1", MemoryKind.CONVERSATION, Map.of("text", "memory"), java.util.Set.of(), Instant.now(), Instant.now(), MemoryStatus.ACTIVE)));
            }

            @Override
            public void update(MemoryUpdateRequest request) {
            }
        };
        AgentMemoryProviderBridge bridge = new AgentMemoryProviderBridge(memoryProvider);
        MemoryResult result = bridge.retrieve(new MemoryQuery("exec-1", MemoryType.CONVERSATION, "q", Map.of()));
        bridge.update(new MemoryUpdate("exec-1", MemoryType.CONVERSATION, Map.of("text", "updated")));

        KnowledgeMemoryRuntime runtime = request -> new RuntimeContext(new MemoryContext(List.of(), Map.of(), "summary"), new RetrievalContext("q", List.of(), Map.of()), Map.of(), Map.of(), Map.of(), Map.of(), List.of("summary"));
        AgentContextBuilderBridge contextBridge = new AgentContextBuilderBridge(runtime);
        RuntimeContext context = contextBridge.build("exec-1", "tenant-1", "user-1", "query", Map.of("x", 1));

        assertEquals(1, result.records().size());
        assertEquals(1, context.assembledSegments().size());
    }
}