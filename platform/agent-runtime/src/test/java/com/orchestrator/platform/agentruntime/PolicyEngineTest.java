package com.orchestrator.platform.agentruntime;

import com.orchestrator.platform.agentruntime.policy.AgentPolicy;
import com.orchestrator.platform.agentruntime.policy.CompositePolicyEngine;
import com.orchestrator.platform.agentruntime.policy.PolicyContext;
import com.orchestrator.platform.agentruntime.policy.PolicyDecision;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class PolicyEngineTest {

    @Test
    void shouldComposePolicyEvaluation() {
        AgentPolicy allowA = new StaticPolicy("cost", true);
        AgentPolicy allowB = new StaticPolicy("latency", true);
        CompositePolicyEngine engine = new CompositePolicyEngine(List.of(allowA, allowB));

        List<PolicyDecision> decisions = engine.evaluate(new PolicyContext(null, null, null));

        assertEquals(2, decisions.size());
    }

    @Test
    void shouldThrowWhenAnyPolicyDenies() {
        AgentPolicy allow = new StaticPolicy("security", true);
        AgentPolicy deny = new StaticPolicy("output", false);
        CompositePolicyEngine engine = new CompositePolicyEngine(List.of(allow, deny));

        assertThrows(IllegalStateException.class, () -> engine.evaluate(new PolicyContext(null, null, null)));
    }

    private record StaticPolicy(String name, boolean allow) implements AgentPolicy {
        @Override
        public PolicyDecision evaluate(PolicyContext context) {
            return allow ? PolicyDecision.allow(name) : PolicyDecision.deny(name, "denied");
        }
    }
}