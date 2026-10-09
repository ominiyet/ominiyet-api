package com.ominiyet.system.dto.response.content;

import lombok.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class WhyOminiyetSectionResponse {

    private UUID id;
    private String tagline;
    private String heading;
    private String subheading;
    private String badgeYears;
    private String badgeTitle;
    private String badgeSubtitle;
    private String backImageUrl;
    private String frontImageUrl;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
