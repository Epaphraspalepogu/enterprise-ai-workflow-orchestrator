package com.orchestrator.app.server.service;

import com.orchestrator.platform.apiplatform.dto.ApiResourceDto;
import com.orchestrator.platform.apiplatform.service.RegistryApiService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RegistryApiServiceImpl implements RegistryApiService {

    private final DemoDataStore store;

    public RegistryApiServiceImpl(DemoDataStore store) {
        this.store = store;
    }

    @Override
    public List<ApiResourceDto> search(String query) {
        return store.registry();
    }
}
