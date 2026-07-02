package com.orchestrator.platform.registry.registry.prompt;

import java.util.List;
import java.util.Map;
import java.util.Set;

public record PromptAsset(
        String template,
        String templateFormat,
        Set<String> libraries,
        List<String> dependencies,
        Map<String, String> variables
) {
    public PromptAsset {
        libraries = libraries == null ? Set.of() : Set.copyOf(libraries);
        dependencies = dependencies == null ? List.of() : List.copyOf(dependencies);
        variables = variables == null ? Map.of() : Map.copyOf(variables);
    }
}