package com.orchestrator.platform.promptruntime.governance;

import java.time.Instant;

public record ReviewHistoryEntry(String reviewer, String note, Instant reviewedAt) {
}