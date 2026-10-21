package com.ominiyet.system.dto.request.content;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class WhySriLankaRequest {

    @NotBlank(message = "Title is required")
    private String title;

    private String badge;

    @NotBlank(message = "Icon is required")
    private String icon;

    @NotBlank(message = "Short description is required")
    private String shortDescription;

    private String fullDescription;

    private String propertyDetails;

    private String locationName;

    private Double latitude;

    private Double longitude;

    private String imageUrl;

    private String videoUrl;

    private String galleryImages;

    private String bestTimeToVisit;

    @Builder.Default
    private Integer displayOrder = 1;

    @Builder.Default
    private Boolean isActive = true;
}
