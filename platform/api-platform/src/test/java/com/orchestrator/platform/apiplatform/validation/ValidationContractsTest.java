package com.orchestrator.platform.apiplatform.validation;

import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ValidationContractsTest {

    @Test
    void shouldApplyValidationContractLayers() {
        RequestValidator<Map<String, Object>> requestValidator = request -> request.containsKey("id") ? List.of() : List.of("missing id");
        ResponseValidator<Map<String, Object>> responseValidator = response -> response.containsKey("status") ? List.of() : List.of("missing status");
        SchemaValidator schemaValidator = (schema, payload) -> payload.contains("required") ? List.of() : List.of("schema mismatch");
        DtoValidator<Map<String, Object>> dtoValidator = dto -> dto.containsKey("name") ? List.of() : List.of("missing name");
        BusinessValidator<Map<String, Object>> businessValidator = dto -> "ACTIVE".equals(dto.get("state")) ? List.of() : List.of("invalid state");
        PolicyValidator<Map<String, Object>> policyValidator = dto -> Boolean.TRUE.equals(dto.get("allowed")) ? List.of() : List.of("policy denied");

        assertTrue(requestValidator.validate(Map.of("id", "1")).isEmpty());
        assertTrue(responseValidator.validate(Map.of("status", "ok")).isEmpty());
        assertEquals("schema mismatch", schemaValidator.validate("schema", "payload").get(0));
        assertEquals("missing name", dtoValidator.validate(Map.of()).get(0));
        assertEquals("invalid state", businessValidator.validateBusinessRules(Map.of("state", "INACTIVE")).get(0));
        assertEquals("policy denied", policyValidator.validatePolicies(Map.of("allowed", false)).get(0));
    }
}