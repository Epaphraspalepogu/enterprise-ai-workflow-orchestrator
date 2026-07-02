package com.orchestrator.app.server.service;

import com.orchestrator.platform.apiplatform.service.ApiContractService;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class ApiContractServiceImpl implements ApiContractService {

    @Override
    public String openApi() {
        return "/v3/api-docs";
    }

    @Override
    public String swagger() {
        return "/swagger-ui/index.html";
    }

    @Override
    public Map<String, String> sdkContracts() {
        return Map.of(
                "typescript", "sdk/typescript",
                "java", "sdk/java",
                "python", "sdk/python"
        );
    }
}
