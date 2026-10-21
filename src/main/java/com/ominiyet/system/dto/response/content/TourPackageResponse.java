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
    private String categoryLabel;
    private String badgeText;
    private String badgeColor;
    private String days;
    private String pax;
    private String vehicleType;
    private String price;
    private String pricePer;
    private String imageUrl;
    private String galleryImages;
    private String youtubeVideoUrl;
    private String route;
    private String overview;
    private String inclusions;
    private String itinerary;
    private String hotels;

    // Geolocation
    private String locationName;
    private Double latitude;
    private Double longitude;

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
                .categoryLabel(entity.getCategoryLabel())
                .badgeText(entity.getBadgeText())
                .badgeColor(entity.getBadgeColor())
                .days(entity.getDays())
                .pax(entity.getPax())
                .vehicleType(entity.getVehicleType())
                .price(entity.getPrice())
                .pricePer(entity.getPricePer())
                .imageUrl(entity.getImageUrl())
                .galleryImages(entity.getGalleryImages())
                .youtubeVideoUrl(entity.getYoutubeVideoUrl())
                .route(entity.getRoute())
                .overview(entity.getOverview())
                .inclusions(entity.getInclusions())
                .itinerary(entity.getItinerary())
                .hotels(entity.getHotels())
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
