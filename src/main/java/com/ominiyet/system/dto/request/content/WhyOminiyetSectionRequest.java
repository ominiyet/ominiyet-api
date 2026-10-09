package com.ominiyet.system.dto.request.content;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class WhyOminiyetSectionRequest {

    @Size(max = 100, message = "Tagline must not exceed 100 characters")
    private String tagline;

    @NotBlank(message = "Heading is required")
    @Size(max = 255, message = "Heading must not exceed 255 characters")
    private String heading;

    @Size(max = 1000, message = "Subheading must not exceed 1000 characters")
    private String subheading;

    @Size(max = 50, message = "Badge years must not exceed 50 characters")
    private String badgeYears;

    @Size(max = 100, message = "Badge title must not exceed 100 characters")
    private String badgeTitle;

    @Size(max = 100, message = "Badge subtitle must not exceed 100 characters")
    private String badgeSubtitle;

    @Size(max = 2048, message = "Back image URL must not exceed 2048 characters")
    private String backImageUrl;

    @Size(max = 2048, message = "Front image URL must not exceed 2048 characters")
    private String frontImageUrl;
}
