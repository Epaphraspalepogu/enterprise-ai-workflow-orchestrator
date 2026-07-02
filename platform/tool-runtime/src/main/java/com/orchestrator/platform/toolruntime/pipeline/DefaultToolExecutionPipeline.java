package com.orchestrator.platform.toolruntime.pipeline;

import com.orchestrator.platform.toolruntime.domain.lifecycle.ToolLifecycleManager;
import com.orchestrator.platform.toolruntime.domain.lifecycle.ToolStateMachine;
import com.orchestrator.platform.toolruntime.domain.model.ToolExecutionResult;
import com.orchestrator.platform.toolruntime.domain.model.ToolRequest;
import com.orchestrator.platform.toolruntime.domain.model.ToolResponse;
import com.orchestrator.platform.toolruntime.domain.model.ToolState;
import com.orchestrator.platform.toolruntime.domain.model.ToolStatistics;
import com.orchestrator.platform.toolruntime.providers.ToolProvider;

import java.time.Duration;
import java.time.Instant;

public final class DefaultToolExecutionPipeline implements ToolExecutionPipeline {

    private final AuthorizationStage authorizationStage;
    private final PolicyEvaluationStage policyEvaluationStage;
    private final ParameterValidationStage parameterValidationStage;
    private final RequestTransformationStage requestTransformationStage;
    private final ProviderResolutionStage providerResolutionStage;
    private final ToolExecutionStage toolExecutionStage;
    private final ResponseValidationStage responseValidationStage;
    private final ResponseTransformationStage responseTransformationStage;
    private final TelemetryStage telemetryStage;

    public DefaultToolExecutionPipeline(AuthorizationStage authorizationStage,
                                        PolicyEvaluationStage policyEvaluationStage,
                                        ParameterValidationStage parameterValidationStage,
                                        RequestTransformationStage requestTransformationStage,
                                        ProviderResolutionStage providerResolutionStage,
                                        ToolExecutionStage toolExecutionStage,
                                        ResponseValidationStage responseValidationStage,
                                        ResponseTransformationStage responseTransformationStage,
                                        TelemetryStage telemetryStage) {
        this.authorizationStage = authorizationStage;
        this.policyEvaluationStage = policyEvaluationStage;
        this.parameterValidationStage = parameterValidationStage;
        this.requestTransformationStage = requestTransformationStage;
        this.providerResolutionStage = providerResolutionStage;
        this.toolExecutionStage = toolExecutionStage;
        this.responseValidationStage = responseValidationStage;
        this.responseTransformationStage = responseTransformationStage;
        this.telemetryStage = telemetryStage;
    }

    @Override
    public ToolExecutionResult execute(ToolRequest request) {
        Instant started = Instant.now();
        ToolLifecycleManager lifecycleManager = new ToolLifecycleManager(new ToolStateMachine());
        try {
            lifecycleManager.moveTo(ToolState.INITIALIZED);
            lifecycleManager.moveTo(ToolState.READY);
            lifecycleManager.moveTo(ToolState.EXECUTING);

            authorizationStage.authorize(request);
            policyEvaluationStage.evaluate(request);
            parameterValidationStage.validate(request);

            ToolRequest transformedRequest = requestTransformationStage.transform(request);
            ToolProvider provider = providerResolutionStage.resolve(transformedRequest);
            ToolResponse rawResponse = toolExecutionStage.execute(provider, transformedRequest);
            responseValidationStage.validate(transformedRequest, rawResponse);
            ToolResponse finalResponse = responseTransformationStage.transform(transformedRequest, rawResponse);

            lifecycleManager.moveTo(ToolState.COMPLETED);
            ToolExecutionResult result = ToolExecutionResult.success(finalResponse,
                    new ToolStatistics(Duration.between(started, Instant.now()), 0, 0.0d, 0, 0));
            telemetryStage.emit(request.definition().metadata().toolId(), provider.metadata().providerId(), result);
            return result;
        } catch (RuntimeException ex) {
            if (lifecycleManager.state() != ToolState.CANCELLED && lifecycleManager.state() != ToolState.FAILED) {
                lifecycleManager.moveTo(ToolState.FAILED);
            }
            ToolExecutionResult failure = ToolExecutionResult.failure(lifecycleManager.state(), ex.getMessage(), ex);
            telemetryStage.emit(request.definition().metadata().toolId(), "unknown", failure);
            return failure;
        }
    }
}