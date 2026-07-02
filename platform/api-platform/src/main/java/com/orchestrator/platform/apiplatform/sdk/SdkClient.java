package com.orchestrator.platform.apiplatform.sdk;

import java.util.Map;

public interface SdkClient {
    Object invoke(String operation, Map<String, Object> request);
}