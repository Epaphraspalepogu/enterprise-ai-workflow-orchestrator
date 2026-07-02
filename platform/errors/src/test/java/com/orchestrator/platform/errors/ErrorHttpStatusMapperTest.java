package com.orchestrator.platform.errors;

import com.orchestrator.platform.common.model.ErrorCode;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ErrorHttpStatusMapperTest {

    @Test
    void shouldMapPolicyDeniedTo403() {
        assertEquals(403, ErrorHttpStatusMapper.statusFor(ErrorCode.POLICY_DENIED));
    }
}