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
public class DestinationRequest {

    private String slug;

    @NotBlank(message = "Destination name is required")
    private String name;

    @NotBlank(message = "Region is required (e.g. cultural, hills, south, wildlife, east)")
    private String region;

    private String regionLabel;

    @NotBlank(message = "Tag is required (e.g. UNESCO Heritage · Cultural Triangle)")
    private String tag;

    @NotBlank(message = "Subtitle/Summary is required")
    private String sub;

    private String badgeText;

    private String badgeIcon;

    @NotBlank(message = "Cover image URL is required")
    private String imageUrl;

    private String galleryImages;

    private String youtubeVideoUrl;

    @Builder.Default
    private Boolean isLarge = false;

    // --- Foreigner Travel Info ---

    private String overview;

    private String bestMonths;

    private String recommendedDuration;

    private String distanceFromVilla;

    private String ticketInfo;

    private String dressCode;

    private String packingTips;

    private String highlights;

    private String villaExperience;

    // --- Geolocation ---

    private String locationName;

    private Double latitude;

    private Double longitude;

    @Builder.Default
    private Integer displayOrder = 1;

    @Builder.Default
    private Boolean isActive = true;
}
