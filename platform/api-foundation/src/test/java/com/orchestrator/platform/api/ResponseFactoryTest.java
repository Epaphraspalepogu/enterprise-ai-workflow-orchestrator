package com.orchestrator.platform.api;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ResponseFactoryTest {

    @Test
    void shouldWrapDataInStandardResponse() {
        var response = ResponseFactory.ok("ok");
        assertEquals("ok", response.getBody().data());
    }
}