package com.orchestrator.platform.workflowdefinition.port;

import java.time.Instant;

public interface Clock {
    Instant now();
}