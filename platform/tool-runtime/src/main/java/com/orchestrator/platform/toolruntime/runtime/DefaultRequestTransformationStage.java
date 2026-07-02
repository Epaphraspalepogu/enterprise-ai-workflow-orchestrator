package com.orchestrator.platform.toolruntime.runtime;

import com.orchestrator.platform.toolruntime.domain.model.ToolRequest;
import com.orchestrator.platform.toolruntime.pipeline.RequestTransformationStage;
import com.orchestrator.platform.toolruntime.validation.RequestTransformer;

import java.util.List;

public final class DefaultRequestTransformationStage implements RequestTransformationStage {

    private final List<RequestTransformer> transformers;

    public DefaultRequestTransformationStage(List<RequestTransformer> transformers) {
        this.transformers = List.copyOf(transformers);
    }

    @Override
    public ToolRequest transform(ToolRequest request) {
        ToolRequest current = request;
        for (RequestTransformer transformer : transformers) {
            current = transformer.transform(current);
        }
        return current;
    }
}