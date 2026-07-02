package com.orchestrator.platform.coredomain;

import com.orchestrator.platform.coredomain.valueobject.JsonSchema;
import com.orchestrator.platform.coredomain.valueobject.Version;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ValueObjectsTest {

    @Test
    void versionComparisonShouldWork() {
        assertTrue(new Version(1, 0, 1).compareTo(new Version(1, 0, 0)) > 0);
    }

    @Test
    void versionNextPatchShouldIncrement() {
        assertEquals("1.2.4", new Version(1, 2, 3).nextPatch().toString());
    }

    @Test
    void jsonSchemaMustBeJsonObject() {
        assertThrows(IllegalArgumentException.class, () -> new JsonSchema("not-json"));
    }
}