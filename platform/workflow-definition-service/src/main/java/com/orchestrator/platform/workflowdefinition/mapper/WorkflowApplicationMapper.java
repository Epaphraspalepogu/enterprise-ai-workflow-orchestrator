package com.orchestrator.platform.workflowdefinition.mapper;

import com.orchestrator.platform.coredomain.workflow.WorkflowAggregate;
import com.orchestrator.platform.coredomain.workflow.WorkflowVersion;
import com.orchestrator.platform.workflowdefinition.dto.VersionDetailsDto;
import com.orchestrator.platform.workflowdefinition.dto.WorkflowDetailsDto;
import com.orchestrator.platform.workflowdefinition.dto.WorkflowSummaryDto;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface WorkflowApplicationMapper {

    WorkflowApplicationMapper INSTANCE = Mappers.getMapper(WorkflowApplicationMapper.class);

    default WorkflowSummaryDto toSummary(WorkflowAggregate aggregate) {
        return new WorkflowSummaryDto(
                aggregate.workflowId().value(),
                aggregate.workspaceId().value(),
                aggregate.name(),
                aggregate.status(),
                aggregate.owner().value(),
                aggregate.tags(),
                aggregate.updatedAt()
        );
    }

    default WorkflowDetailsDto toDetails(WorkflowAggregate aggregate) {
        return new WorkflowDetailsDto(
                aggregate.workflowId().value(),
                aggregate.workspaceId().value(),
                aggregate.name(),
                aggregate.description(),
                aggregate.status(),
                aggregate.enabled(),
                aggregate.trigger(),
                aggregate.variables(),
                aggregate.metadata(),
                aggregate.nodes(),
                aggregate.edges(),
                aggregate.tags(),
                aggregate.owner().value(),
                aggregate.updatedBy().value(),
                aggregate.updatedAt()
        );
    }

    default VersionDetailsDto toVersionDetails(WorkflowVersion workflowVersion) {
        return new VersionDetailsDto(
                workflowVersion.version(),
                workflowVersion.status(),
                workflowVersion.createdAt(),
                workflowVersion.nodes().size(),
                workflowVersion.edges().size()
        );
    }
}