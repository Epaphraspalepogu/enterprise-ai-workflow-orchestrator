package com.orchestrator.platform.persistence;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

class SpecificationTest {

    @Test
    void shouldEvaluatePredicate() {
        Specification<String> specification = value -> value.startsWith("ten_");

        assertTrue(specification.isSatisfiedBy("ten_1"));
    }
}