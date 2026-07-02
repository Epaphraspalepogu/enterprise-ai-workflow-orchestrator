package com.orchestrator.platform.knowledgememoryruntime.runtime;

import com.orchestrator.platform.knowledgememoryruntime.context.ContextRequest;
import com.orchestrator.platform.knowledgememoryruntime.context.RuntimeContext;

public interface KnowledgeMemoryRuntime {
    RuntimeContext buildContext(ContextRequest request);
}