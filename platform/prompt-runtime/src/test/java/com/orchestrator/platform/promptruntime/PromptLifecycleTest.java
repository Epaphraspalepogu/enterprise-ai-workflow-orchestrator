package com.orchestrator.platform.promptruntime;

import com.orchestrator.platform.promptruntime.domain.model.PromptLifecycleOperation;
import com.orchestrator.platform.promptruntime.domain.model.PromptLifecycleState;
import com.orchestrator.platform.promptruntime.lifecycle.PromptLifecycleValidator;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;

class PromptLifecycleTest {

    private final PromptLifecycleValidator validator = new PromptLifecycleValidator();

    @Test
    void shouldAllowValidTransitions() {
        assertDoesNotThrow(() -> validator.validate(PromptLifecycleState.DRAFT, PromptLifecycleOperation.MOVE_TO_REVIEW));
        assertDoesNotThrow(() -> validator.validate(PromptLifecycleState.APPROVED, PromptLifecycleOperation.PUBLISH));
    }

    @Test
    void shouldRejectInvalidTransitions() {
        assertThrows(IllegalStateException.class,
                () -> validator.validate(PromptLifecycleState.PUBLISHED, PromptLifecycleOperation.APPROVE));
    }
}