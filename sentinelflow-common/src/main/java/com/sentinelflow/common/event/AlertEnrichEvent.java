package com.sentinelflow.common.event;

import java.time.Instant;
import java.util.UUID;

public record AlertEnrichEvent(
        UUID alertId,
        String sourceIp,
        String ruleName,
        long eventCount,
        Instant triggeredAt
) {
}
