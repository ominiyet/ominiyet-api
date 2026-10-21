package com.ominiyet.system.dto.response.content;

import com.ominiyet.system.entity.content.Room;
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
public class RoomResponse {

    private UUID id;
    private String slug;
    private String title;
    private String subTitle;
    private String roomType;
    private String price;
    private String period;
    private String guests;
    private Integer maxAdults;
    private Integer maxChildren;
    private String size;
    private String bedConfiguration;
    private String primaryImage;
    private String galleryImages;
    private String videoUrl;
    private String features;
    private String notAllowedThings;
    private String overview;
    private Integer displayOrder;
    private boolean active;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public static RoomResponse fromEntity(Room entity) {
        if (entity == null) return null;
        return RoomResponse.builder()
                .id(entity.getId())
                .slug(entity.getSlug())
                .title(entity.getTitle())
                .subTitle(entity.getSubTitle())
                .roomType(entity.getRoomType())
                .price(entity.getPrice())
                .period(entity.getPeriod())
                .guests(entity.getGuests())
                .maxAdults(entity.getMaxAdults())
                .maxChildren(entity.getMaxChildren())
                .size(entity.getSize())
                .bedConfiguration(entity.getBedConfiguration())
                .primaryImage(entity.getPrimaryImage())
                .galleryImages(entity.getGalleryImages())
                .videoUrl(entity.getVideoUrl())
                .features(entity.getFeatures())
                .notAllowedThings(entity.getNotAllowedThings())
                .overview(entity.getOverview())
                .displayOrder(entity.getDisplayOrder())
                .active(entity.isActive())
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                .build();
    }
}
