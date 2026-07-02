package com.orchestrator.platform.agentruntime;

import com.orchestrator.platform.agentruntime.modelrouting.DefaultModelRouter;
import com.orchestrator.platform.agentruntime.modelrouting.FirstMatchSelectionPolicy;
import com.orchestrator.platform.agentruntime.modelrouting.ModelCapabilities;
import com.orchestrator.platform.agentruntime.modelrouting.ModelConfiguration;
import com.orchestrator.platform.agentruntime.modelrouting.ModelMetadata;
import com.orchestrator.platform.agentruntime.modelrouting.ModelProvider;
import com.orchestrator.platform.agentruntime.modelrouting.ModelRequest;
import com.orchestrator.platform.agentruntime.modelrouting.ModelResponse;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ModelRoutingTest {

    @Test
    void shouldRouteToSelectedProvider() {
        ModelProvider provider = new FakeProvider("provider-a", "model-a");
        DefaultModelRouter router = new DefaultModelRouter(List.of(provider), new FirstMatchSelectionPolicy());
        ModelRequest request = new ModelRequest("hello", new ModelConfiguration(0.1, 1000, "low", "low", Map.of()), Map.of(), null);

        ModelResponse response = router.route(request);

        assertEquals("ok:model-a", response.text());
        assertEquals("model-a", router.selectModel(request).metadata().modelId());
    }

    private record FakeProvider(String providerName, String modelId) implements ModelProvider {
        @Override
        public boolean supports(ModelRequest request) {
            return true;
        }

        @Override
        public ModelMetadata metadata() {
            return new ModelMetadata(modelId, providerName, "global", "balanced", Map.of());
        }

        @Override
        public ModelCapabilities capabilities() {
            return new ModelCapabilities(Set.of("text"), Set.of("safety"), true, true);
        }

        @Override
        public ModelResponse infer(ModelRequest request) {
            return new ModelResponse("ok:" + modelId, Map.of("answer", 42), 10, 20, 0.01d);
        }
    }
}