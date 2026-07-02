package com.orchestrator.platform.agentruntime;

import com.orchestrator.platform.agentruntime.domain.model.AgentOutput;
import com.orchestrator.platform.agentruntime.guardrail.OutputValidation;
import com.orchestrator.platform.agentruntime.runtime.DefaultOutputValidationStage;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertThrows;

class GuardrailsTest {

    @Test
    void shouldApplyOutputValidationGuardrail() {
        OutputValidation validator = output -> {
            if (!output.payload().containsKey("required")) {
                throw new IllegalStateException("missing required field");
            }
        };

        DefaultOutputValidationStage stage = new DefaultOutputValidationStage(List.of(validator));

        assertThrows(IllegalStateException.class,
                () -> stage.validate(new AgentOutput(Map.of("x", 1), "reason", 0.5d)));
    }
}