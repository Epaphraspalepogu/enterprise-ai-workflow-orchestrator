package com.orchestrator.platform.persistence;

import com.orchestrator.platform.common.pagination.PageRequest;

public record PageQuery(String tenantId, PageRequest pageRequest) {
}