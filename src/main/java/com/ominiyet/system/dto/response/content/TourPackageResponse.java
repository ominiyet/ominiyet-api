package com.ominiyet.system.dto.response.content;

import com.ominiyet.system.entity.content.TourPackage;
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
public class TourPackageResponse {

    private UUID id;
    private String slug;
    private String title;
    private String category;
    private String badgeText;
    private String badgeColor;
    private String imageUrl;
    private String galleryImages;
    private String meta;
    private String inclusions;
    private String description;
    private String price;
    private String pricePer;
    private String youtubeVideoUrl;
    private String itineraryDetails;
    private Integer displayOrder;
    private boolean isActive;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public static TourPackageResponse fromEntity(TourPackage entity) {
        if (entity == null) return null;
        return TourPackageResponse.builder()
                .id(entity.getId())
                .slug(entity.getSlug())
                .title(entity.getTitle())
                .category(entity.getCategory())
                .badgeText(entity.getBadgeText())
                .badgeColor(entity.getBadgeColor())
                .imageUrl(entity.getImageUrl())
                .galleryImages(entity.getGalleryImages())
                .meta(entity.getMeta())
                .inclusions(entity.getInclusions())
                .description(entity.getDescription())
                .price(entity.getPrice())
                .pricePer(entity.getPricePer())
                .youtubeVideoUrl(entity.getYoutubeVideoUrl())
                .itineraryDetails(entity.getItineraryDetails())
                .displayOrder(entity.getDisplayOrder())
                .isActive(entity.isActive())
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                .build();
    }
}
