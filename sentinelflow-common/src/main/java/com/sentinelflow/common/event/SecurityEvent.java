package com.sentinelflow.common.event;

import com.sentinelflow.common.enums.EventType;

import java.time.Instant;
import java.util.Map;
import java.util.UUID;

public record SecurityEvent(
        UUID eventId,
        String sourceIp,
        EventType eventType,
        String principal,
        String serviceName,
        Instant timestamp,
        Map<String, Object> metadata
) {
}
