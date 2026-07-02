package com.orchestrator.platform.distributedexecution.faulttolerance;

public interface LeaseRecoveryService {
    boolean recoverLease(String leaseId, String newOwnerId);
}