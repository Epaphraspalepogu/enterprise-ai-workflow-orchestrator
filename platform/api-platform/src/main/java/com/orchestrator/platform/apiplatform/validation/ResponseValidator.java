package com.orchestrator.platform.apiplatform.validation;

import java.util.List;

public interface ResponseValidator<T> {
    List<String> validate(T response);
}