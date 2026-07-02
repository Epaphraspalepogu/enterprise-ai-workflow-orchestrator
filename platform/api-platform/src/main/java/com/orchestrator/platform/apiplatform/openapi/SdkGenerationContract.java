package com.orchestrator.platform.apiplatform.openapi;

import java.util.Set;

public interface SdkGenerationContract {
    Set<String> supportedLanguages();

    String generateClientContract(String language);
}