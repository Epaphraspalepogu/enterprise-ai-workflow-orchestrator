package com.orchestrator.platform.api;

import com.orchestrator.platform.common.constants.PlatformConstants;
import com.orchestrator.platform.telemetry.CorrelationContext;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.UUID;

public class RequestLoggingFilter extends OncePerRequestFilter {

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {
        String correlationId = headerOrGenerated(request, PlatformConstants.HEADER_CORRELATION_ID, "corr");
        String traceId = headerOrGenerated(request, PlatformConstants.HEADER_TRACE_ID, "trace");
        String tenantId = request.getHeader("X-Tenant-Id");
        CorrelationContext.put(tenantId, correlationId, traceId);

        try {
            filterChain.doFilter(request, response);
        } finally {
            CorrelationContext.clear();
        }
    }

    private String headerOrGenerated(HttpServletRequest request, String name, String prefix) {
        String value = request.getHeader(name);
        if (value == null || value.isBlank()) {
            return prefix + "_" + UUID.randomUUID().toString().replace("-", "");
        }
        return value;
    }
}