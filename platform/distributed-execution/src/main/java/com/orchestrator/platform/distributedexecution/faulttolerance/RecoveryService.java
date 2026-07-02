package com.orchestrator.platform.distributedexecution.faulttolerance;

import com.orchestrator.platform.distributedexecution.checkpoint.RecoveryPlan;

public interface RecoveryService {
    void recover(RecoveryPlan recoveryPlan);
}