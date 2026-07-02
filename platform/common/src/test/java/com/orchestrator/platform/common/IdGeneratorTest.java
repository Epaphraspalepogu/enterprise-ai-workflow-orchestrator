package com.orchestrator.platform.common;

import com.orchestrator.platform.common.util.IdGenerator;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

class IdGeneratorTest {

    @Test
    void newIdShouldApplyPrefix() {
        String generated = IdGenerator.newId("evt");

        assertTrue(generated.startsWith("evt_"));
    }
}