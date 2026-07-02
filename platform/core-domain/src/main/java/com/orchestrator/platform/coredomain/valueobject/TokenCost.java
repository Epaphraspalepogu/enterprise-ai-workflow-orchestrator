package com.orchestrator.platform.coredomain.valueobject;

import java.math.BigDecimal;

public record TokenCost(long tokens, BigDecimal amountUsd) {
    public TokenCost {
        if (tokens < 0) {
            throw new IllegalArgumentException("tokens must be positive");
        }
        if (amountUsd == null || amountUsd.signum() < 0) {
            throw new IllegalArgumentException("amountUsd must be positive");
        }
    }
}