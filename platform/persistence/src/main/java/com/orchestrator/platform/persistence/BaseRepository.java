package com.orchestrator.platform.persistence;

import com.orchestrator.platform.common.pagination.PageResult;
import com.orchestrator.platform.interfaces.Repository;

import java.util.Optional;

public interface BaseRepository<T extends TenantScoped, ID> extends Repository<T, ID> {
    Optional<T> findByIdAndTenantId(ID id, String tenantId);

    PageResult<T> findAllByTenantId(String tenantId, PageQuery pageQuery);

    void softDelete(ID id, String tenantId, String deletedBy);
}