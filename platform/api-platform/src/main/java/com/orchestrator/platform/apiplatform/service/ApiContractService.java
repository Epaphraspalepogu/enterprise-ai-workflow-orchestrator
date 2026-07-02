package com.orchestrator.platform.apiplatform.service;

import java.util.Map;

public interface ApiContractService {
    String openApi();

    String swagger();

    Map<String, String> sdkContracts();
}