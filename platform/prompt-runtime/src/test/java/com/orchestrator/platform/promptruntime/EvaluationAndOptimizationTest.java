package com.orchestrator.platform.promptruntime;

import com.orchestrator.platform.promptruntime.evaluation.*;
import com.orchestrator.platform.promptruntime.optimization.*;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;

class EvaluationAndOptimizationTest {

    @Test
    void shouldSupportEvaluationAndOptimizationContracts() {
        PromptEvaluator evaluator = request -> new EvaluationResult(true, List.of(new EvaluationMetric("coverage", 0.9d, "ok")), "passed");
        PromptOptimizer optimizer = prompt -> prompt.replaceAll("\\s+", " ").trim();
        TokenEstimator tokenEstimator = String::length;
        CostEstimator costEstimator = prompt -> prompt.length() * 0.001d;
        ComplexityAnalyzer complexityAnalyzer = String::length;
        PromptScorer promptScorer = prompt -> 0.8d;

        EvaluationResult result = evaluator.evaluate(new EvaluationRequest(null, new EvaluationDataset("d1", List.of(Map.of())), new EvaluationSuite("s1", List.of(new EvaluationScenario("sc1", "name", Map.of())))));
        String optimized = optimizer.optimize(" Hello   world ");

        assertEquals(true, result.passed());
        assertEquals("Hello world", optimized);
        assertEquals(11, tokenEstimator.estimate(optimized));
        assertEquals(11, complexityAnalyzer.score(optimized));
        assertEquals(0.8d, promptScorer.score(optimized));
        assertEquals(0.011d, costEstimator.estimate(optimized));
    }
}