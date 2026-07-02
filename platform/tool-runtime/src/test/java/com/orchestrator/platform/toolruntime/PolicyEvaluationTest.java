package com.orchestrator.platform.toolruntime;

import com.orchestrator.platform.toolruntime.policy.CompositeToolPolicyEngine;
import com.orchestrator.platform.toolruntime.policy.PolicyDecision;
import com.orchestrator.platform.toolruntime.policy.ToolPolicy;
import com.orchestrator.platform.toolruntime.policy.ToolPolicyContext;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class PolicyEvaluationTest {

    @Test
    void shouldEvaluatePolicies() {
        CompositeToolPolicyEngine engine = new CompositeToolPolicyEngine(List.of(
                new StaticPolicy("security", true),
                new StaticPolicy("cost", true)
        ));

        List<PolicyDecision> decisions = engine.evaluate(new ToolPolicyContext(null));

        assertEquals(2, decisions.size());
    }

    @Test
    void shouldFailOnDeniedPolicy() {
        CompositeToolPolicyEngine engine = new CompositeToolPolicyEngine(List.of(
                new StaticPolicy("security", true),
                new StaticPolicy("rate-limit", false)
        ));

        assertThrows(IllegalStateException.class, () -> engine.evaluate(new ToolPolicyContext(null)));
    }

    private record StaticPolicy(String name, boolean allow) implements ToolPolicy {
        @Override
        public PolicyDecision evaluate(ToolPolicyContext context) {
            return allow ? PolicyDecision.allow(name) : PolicyDecision.deny(name, "denied");
        }
    }
}