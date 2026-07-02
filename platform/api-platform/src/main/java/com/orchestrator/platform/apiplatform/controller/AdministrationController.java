package com.orchestrator.platform.apiplatform.controller;

import com.orchestrator.platform.api.PaginationResponse;
import com.orchestrator.platform.api.StandardResponse;
import com.orchestrator.platform.apiplatform.dto.ApiResourceDto;
import com.orchestrator.platform.apiplatform.service.AdministrationApiService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/admin")
public class AdministrationController {

    private final AdministrationApiService administrationApiService;

    public AdministrationController(AdministrationApiService administrationApiService) {
        this.administrationApiService = administrationApiService;
    }

    @GetMapping("/platform")
    public StandardResponse<ApiResourceDto> platformStatus() {
        return new StandardResponse<>(administrationApiService.platformStatus());
    }

    @GetMapping("/users")
    public PaginationResponse<ApiResourceDto> users() {
        List<ApiResourceDto> users = administrationApiService.users();
        return new PaginationResponse<>(users, users.size(), users.size(), null);
    }

    @GetMapping("/organizations")
    public PaginationResponse<ApiResourceDto> organizations() {
        List<ApiResourceDto> organizations = administrationApiService.organizations();
        return new PaginationResponse<>(organizations, organizations.size(), organizations.size(), null);
    }

    @GetMapping("/workspaces")
    public PaginationResponse<ApiResourceDto> workspaces() {
        List<ApiResourceDto> workspaces = administrationApiService.workspaces();
        return new PaginationResponse<>(workspaces, workspaces.size(), workspaces.size(), null);
    }

    @GetMapping("/projects")
    public PaginationResponse<ApiResourceDto> projects() {
        List<ApiResourceDto> projects = administrationApiService.projects();
        return new PaginationResponse<>(projects, projects.size(), projects.size(), null);
    }
}