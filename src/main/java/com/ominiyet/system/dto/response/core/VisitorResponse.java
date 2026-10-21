package com.ominiyet.system.dto.response.core;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class VisitorResponse {
    private UUID id;
    private String ipAddress;
    private Double latitude;
    private Double longitude;
    private Double accuracy;
    private String city;
    private String country;
    private String countryCode;
    private String pageUrl;
    private String referrer;
    private String userAgent;
    private String device;
    private LocalDateTime visitedAt;
}
