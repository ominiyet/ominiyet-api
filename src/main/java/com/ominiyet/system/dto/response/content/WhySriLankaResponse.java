package com.ominiyet.system.dto.response.content;

import com.ominiyet.system.entity.content.WhySriLankaReason;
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
public class WhySriLankaResponse {

    private UUID id;
    private String title;
    private String badge;
    private String icon;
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
    private Integer displayOrder;
    private boolean isActive;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public static WhySriLankaResponse fromEntity(WhySriLankaReason entity) {
        if (entity == null) return null;
        return WhySriLankaResponse.builder()
                .id(entity.getId())
                .title(entity.getTitle())
                .badge(entity.getBadge())
                .icon(entity.getIcon())
                .shortDescription(entity.getShortDescription())
                .fullDescription(entity.getFullDescription())
                .propertyDetails(entity.getPropertyDetails())
                .locationName(entity.getLocationName())
                .latitude(entity.getLatitude())
                .longitude(entity.getLongitude())
                .imageUrl(entity.getImageUrl())
                .videoUrl(entity.getVideoUrl())
                .galleryImages(entity.getGalleryImages())
                .bestTimeToVisit(entity.getBestTimeToVisit())
                .displayOrder(entity.getDisplayOrder())
                .isActive(entity.isActive())
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                .build();
    }
}
