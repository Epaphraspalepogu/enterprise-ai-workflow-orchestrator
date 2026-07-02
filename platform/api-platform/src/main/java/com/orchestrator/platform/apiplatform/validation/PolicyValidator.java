package com.orchestrator.platform.apiplatform.validation;

import java.util.List;

public interface PolicyValidator<T> {
    List<String> validatePolicies(T dto);
}