package com.orchestrator.platform.toolruntime.runtime;

import com.orchestrator.platform.toolruntime.domain.model.ToolRequest;
import com.orchestrator.platform.toolruntime.domain.model.ToolResponse;
import com.orchestrator.platform.toolruntime.pipeline.ResponseTransformationStage;
import com.orchestrator.platform.toolruntime.validation.ResponseTransformer;

import java.util.List;

public final class DefaultResponseTransformationStage implements ResponseTransformationStage {

    private final List<ResponseTransformer> transformers;

    public DefaultResponseTransformationStage(List<ResponseTransformer> transformers) {
        this.transformers = List.copyOf(transformers);
    }

    @Override
    public ToolResponse transform(ToolRequest request, ToolResponse response) {
        ToolResponse current = response;
        for (ResponseTransformer transformer : transformers) {
            current = transformer.transform(request, current);
        }
        return current;
    }
}