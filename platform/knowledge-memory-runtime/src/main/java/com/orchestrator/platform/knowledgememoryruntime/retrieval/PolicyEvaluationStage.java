package com.orchestrator.platform.knowledgememoryruntime.retrieval;

import com.orchestrator.platform.knowledgememoryruntime.context.RuntimeContext;

public interface PolicyEvaluationStage {
    RuntimeContext evaluate(RuntimeContext runtimeContext);
}