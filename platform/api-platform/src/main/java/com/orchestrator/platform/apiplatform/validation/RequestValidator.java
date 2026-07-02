package com.orchestrator.platform.apiplatform.validation;

import java.util.List;

public interface RequestValidator<T> {
    List<String> validate(T request);
}