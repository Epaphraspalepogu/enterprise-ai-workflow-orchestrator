package com.orchestrator.platform.agentruntime;

import com.orchestrator.platform.agentruntime.domain.model.AgentContext;
import com.orchestrator.platform.agentruntime.domain.model.AgentOutput;
import com.orchestrator.platform.agentruntime.memory.MemoryProvider;
import com.orchestrator.platform.agentruntime.memory.MemoryQuery;
import com.orchestrator.platform.agentruntime.memory.MemoryResult;
import com.orchestrator.platform.agentruntime.memory.MemoryUpdate;
import com.orchestrator.platform.agentruntime.runtime.DefaultMemoryRetrievalStage;
import com.orchestrator.platform.agentruntime.runtime.DefaultMemoryUpdateStage;
import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;

class MemoryContractsTest {

    @Test
    void shouldRetrieveAndUpdateMemoryUsingContracts() {
        InMemoryProvider provider = new InMemoryProvider();
        DefaultMemoryRetrievalStage retrievalStage = new DefaultMemoryRetrievalStage(provider);
        DefaultMemoryUpdateStage updateStage = new DefaultMemoryUpdateStage(provider);
        AgentContext context = new AgentContext("e-1", "w-1", "1.0.0", "tenant", "user", "trace", "corr", Map.of(), Instant.now());

        MemoryResult result = retrievalStage.retrieve(context);
        updateStage.update(context, new AgentOutput(Map.of("k", "v"), "reason", 0.8d));

        assertEquals(1, result.records().size());
        assertEquals(1, provider.updates.size());
    }

    private static final class InMemoryProvider implements MemoryProvider {
        private final List<MemoryUpdate> updates = new ArrayList<>();

        @Override
        public MemoryResult retrieve(MemoryQuery query) {
            return new MemoryResult(List.of(Map.of("query", query.queryText())));
        }

        @Override
        public void update(MemoryUpdate update) {
            updates.add(update);
        }
    }
}