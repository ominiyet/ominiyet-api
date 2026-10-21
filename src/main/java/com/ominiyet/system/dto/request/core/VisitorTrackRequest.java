package com.ominiyet.system.dto.request.core;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class VisitorTrackRequest {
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
}
