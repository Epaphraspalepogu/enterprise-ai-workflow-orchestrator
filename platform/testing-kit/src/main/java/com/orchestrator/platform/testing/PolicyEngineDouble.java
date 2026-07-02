package com.orchestrator.platform.testing;

public final class PolicyEngineDouble {

    public enum Decision {
        ALLOW,
        WARN,
        DENY
    }

    private Decision nextDecision = Decision.ALLOW;

    public void setNextDecision(Decision nextDecision) {
        this.nextDecision = nextDecision;
    }

    public Decision evaluate() {
        return nextDecision;
    }
}