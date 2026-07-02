package com.orchestrator.platform.apiplatform.controller;

import com.orchestrator.platform.api.StandardResponse;
import com.orchestrator.platform.apiplatform.service.ApiContractService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/contracts")
public class ApiContractController {

    private final ApiContractService apiContractService;

    public ApiContractController(ApiContractService apiContractService) {
        this.apiContractService = apiContractService;
    }

    @GetMapping("/openapi")
    public StandardResponse<String> openApi() {
        return new StandardResponse<>(apiContractService.openApi());
    }

    @GetMapping("/swagger")
    public StandardResponse<String> swagger() {
        return new StandardResponse<>(apiContractService.swagger());
    }

    @GetMapping("/sdk")
    public StandardResponse<Map<String, String>> sdk() {
        return new StandardResponse<>(apiContractService.sdkContracts());
    }
}