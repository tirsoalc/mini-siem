package com.sentinelflow.common.event;

import com.sentinelflow.common.enums.EventType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.Instant;
import java.util.Map;

public record SecurityEventRequest(
        @NotBlank(message = "sourceIp is required")
        String sourceIp,

        @NotNull(message = "eventType is required")
        EventType eventType,

        @NotBlank(message= "principal is required")
        String principal,

        String serviceName,
        Instant timestamp,
        Map<String, Object> metadata
) {
}
