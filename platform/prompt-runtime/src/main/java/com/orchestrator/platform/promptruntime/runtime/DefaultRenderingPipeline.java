package com.orchestrator.platform.promptruntime.runtime;

import com.orchestrator.platform.promptruntime.domain.model.PromptContext;
import com.orchestrator.platform.promptruntime.domain.model.PromptDefinition;
import com.orchestrator.platform.promptruntime.domain.model.PromptOutput;
import com.orchestrator.platform.promptruntime.domain.model.PromptVariables;
import com.orchestrator.platform.promptruntime.optimization.TokenEstimator;

public final class DefaultRenderingPipeline implements RenderingPipeline {

    private final VariableResolutionStage variableResolutionStage;
    private final TemplateCompositionStage templateCompositionStage;
    private final ConditionalBlocksStage conditionalBlocksStage;
    private final FormattingStage formattingStage;
    private final ValidationStage validationStage;
    private final OptimizationStage optimizationStage;
    private final PolicyEvaluationStage policyEvaluationStage;
    private final TokenEstimator tokenEstimator;

    public DefaultRenderingPipeline(VariableResolutionStage variableResolutionStage,
                                    TemplateCompositionStage templateCompositionStage,
                                    ConditionalBlocksStage conditionalBlocksStage,
                                    FormattingStage formattingStage,
                                    ValidationStage validationStage,
                                    OptimizationStage optimizationStage,
                                    PolicyEvaluationStage policyEvaluationStage,
                                    TokenEstimator tokenEstimator) {
        this.variableResolutionStage = variableResolutionStage;
        this.templateCompositionStage = templateCompositionStage;
        this.conditionalBlocksStage = conditionalBlocksStage;
        this.formattingStage = formattingStage;
        this.validationStage = validationStage;
        this.optimizationStage = optimizationStage;
        this.policyEvaluationStage = policyEvaluationStage;
        this.tokenEstimator = tokenEstimator;
    }

    @Override
    public PromptOutput render(PromptDefinition definition, PromptVariables variables, PromptContext context) {
        PromptVariables resolved = variableResolutionStage.resolve(variables, context);
        String composed = templateCompositionStage.compose(definition);
        String conditional = conditionalBlocksStage.apply(composed, resolved);
        String formatted = formattingStage.format(conditional);
        validationStage.validate(definition, resolved, formatted);
        String optimized = optimizationStage.optimize(formatted);
        policyEvaluationStage.evaluate(definition, resolved, optimized);
        return new PromptOutput(optimized, resolved.values(), tokenEstimator.estimate(optimized));
    }
}