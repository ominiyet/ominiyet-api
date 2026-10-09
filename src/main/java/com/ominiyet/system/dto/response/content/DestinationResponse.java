package com.ominiyet.system.dto.response.content;

import com.ominiyet.system.entity.content.Destination;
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
public class DestinationResponse {

    private UUID id;
    private String slug;
    private String name;
    private String region;
    private String regionLabel;
    private String tag;
    private String sub;
    private String badgeText;
    private String badgeIcon;
    private String imageUrl;
    private String galleryImages;
    private String youtubeVideoUrl;
    private boolean isLarge;

    // Foreigner Travel Info
    private String overview;
    private String bestMonths;
    private String recommendedDuration;
    private String distanceFromVilla;
    private String ticketInfo;
    private String dressCode;
    private String packingTips;
    private String highlights;
    private String villaExperience;

    // Geolocation
    private String locationName;
    private Double latitude;
    private Double longitude;

    private Integer displayOrder;
    private boolean isActive;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public static DestinationResponse fromEntity(Destination entity) {
        if (entity == null) return null;
        return DestinationResponse.builder()
                .id(entity.getId())
                .slug(entity.getSlug())
                .name(entity.getName())
                .region(entity.getRegion())
                .regionLabel(entity.getRegionLabel())
                .tag(entity.getTag())
                .sub(entity.getSub())
                .badgeText(entity.getBadgeText())
                .badgeIcon(entity.getBadgeIcon())
                .imageUrl(entity.getImageUrl())
                .galleryImages(entity.getGalleryImages())
                .youtubeVideoUrl(entity.getYoutubeVideoUrl())
                .isLarge(entity.isLarge())
                .overview(entity.getOverview())
                .bestMonths(entity.getBestMonths())
                .recommendedDuration(entity.getRecommendedDuration())
                .distanceFromVilla(entity.getDistanceFromVilla())
                .ticketInfo(entity.getTicketInfo())
                .dressCode(entity.getDressCode())
                .packingTips(entity.getPackingTips())
                .highlights(entity.getHighlights())
                .villaExperience(entity.getVillaExperience())
                .locationName(entity.getLocationName())
                .latitude(entity.getLatitude())
                .longitude(entity.getLongitude())
                .displayOrder(entity.getDisplayOrder())
                .isActive(entity.isActive())
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                .build();
    }
}
