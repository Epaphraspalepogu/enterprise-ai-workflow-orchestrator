package com.orchestrator.platform.knowledgememoryruntime;

import com.orchestrator.platform.knowledgememoryruntime.domain.lifecycle.MemoryLifecycleValidator;
import com.orchestrator.platform.knowledgememoryruntime.domain.model.MemoryLifecycleOperation;
import com.orchestrator.platform.knowledgememoryruntime.domain.model.MemoryStatus;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;

class MemoryLifecycleTest {

    private final MemoryLifecycleValidator validator = new MemoryLifecycleValidator();

    @Test
    void shouldAllowValidOperations() {
        assertDoesNotThrow(() -> validator.validate(MemoryStatus.ACTIVE, MemoryLifecycleOperation.SNAPSHOT));
        assertDoesNotThrow(() -> validator.validate(MemoryStatus.ARCHIVED, MemoryLifecycleOperation.RESTORE));
    }

    @Test
    void shouldRejectInvalidOperations() {
        assertThrows(IllegalStateException.class,
                () -> validator.validate(MemoryStatus.DELETED, MemoryLifecycleOperation.UPDATE));
    }
}