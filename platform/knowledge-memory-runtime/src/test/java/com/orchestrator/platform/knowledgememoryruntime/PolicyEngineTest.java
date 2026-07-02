package com.orchestrator.platform.knowledgememoryruntime;

import com.orchestrator.platform.knowledgememoryruntime.context.RuntimeContext;
import com.orchestrator.platform.knowledgememoryruntime.policies.CompositePolicyEngine;
import com.orchestrator.platform.knowledgememoryruntime.policies.PolicyContext;
import com.orchestrator.platform.knowledgememoryruntime.policies.PolicyDecision;
import com.orchestrator.platform.knowledgememoryruntime.policies.RuntimePolicy;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;

class PolicyEngineTest {

    @Test
    void shouldAllowCompositePolicies() {
        CompositePolicyEngine engine = new CompositePolicyEngine(List.of(new StaticPolicy("retention", true), new StaticPolicy("privacy", true)));
        assertDoesNotThrow(() -> engine.evaluate(new PolicyContext(new RuntimeContext(null, null, Map.of(), Map.of(), Map.of(), Map.of(), List.of()))));
    }

    @Test
    void shouldRejectDeniedPolicy() {
        CompositePolicyEngine engine = new CompositePolicyEngine(List.of(new StaticPolicy("retention", true), new StaticPolicy("access", false)));
        assertThrows(IllegalStateException.class,
                () -> engine.evaluate(new PolicyContext(new RuntimeContext(null, null, Map.of(), Map.of(), Map.of(), Map.of(), List.of()))));
    }

    private record StaticPolicy(String name, boolean allow) implements RuntimePolicy {
        @Override
        public PolicyDecision evaluate(PolicyContext context) {
            return allow ? PolicyDecision.allow(name) : PolicyDecision.deny(name, "denied");
        }
    }
}