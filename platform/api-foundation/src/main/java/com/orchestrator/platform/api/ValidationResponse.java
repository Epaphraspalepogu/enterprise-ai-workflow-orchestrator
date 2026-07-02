package com.orchestrator.platform.api;

import java.util.List;

public record ValidationResponse(APIError error, List<String> fieldErrors) {
}