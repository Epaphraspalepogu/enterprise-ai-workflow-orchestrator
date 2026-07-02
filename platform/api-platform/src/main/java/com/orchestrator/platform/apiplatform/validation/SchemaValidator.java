package com.orchestrator.platform.apiplatform.validation;

import java.util.List;

public interface SchemaValidator {
    List<String> validate(String schema, String payload);
}