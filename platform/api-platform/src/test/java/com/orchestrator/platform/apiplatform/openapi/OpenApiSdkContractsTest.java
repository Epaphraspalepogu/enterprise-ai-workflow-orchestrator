package com.orchestrator.platform.apiplatform.openapi;

import com.orchestrator.platform.apiplatform.service.ApiContractService;
import org.junit.jupiter.api.Test;

import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class OpenApiSdkContractsTest {

    @Test
    void shouldRepresentOpenApiAndSdkContracts() {
        OpenApiContractProvider contractProvider = new OpenApiContractProvider() {
            @Override
            public String openApiSpec() {
                return "openapi: 3.1.0";
            }

            @Override
            public String swaggerSpec() {
                return "swagger: 2.0";
            }
        };
        SdkGenerationContract sdkGenerationContract = new SdkGenerationContract() {
            @Override
            public Set<String> supportedLanguages() {
                return Set.of("java", "python", "typescript", "go", "dotnet");
            }

            @Override
            public String generateClientContract(String language) {
                return language + "-sdk-contract";
            }
        };
        ApiContractService apiContractService = new ApiContractService() {
            @Override
            public String openApi() {
                return contractProvider.openApiSpec();
            }

            @Override
            public String swagger() {
                return contractProvider.swaggerSpec();
            }

            @Override
            public Map<String, String> sdkContracts() {
                return Map.of("java", sdkGenerationContract.generateClientContract("java"));
            }
        };

        assertTrue(sdkGenerationContract.supportedLanguages().contains("python"));
        assertEquals("openapi: 3.1.0", apiContractService.openApi());
        assertEquals("java-sdk-contract", apiContractService.sdkContracts().get("java"));
    }
}