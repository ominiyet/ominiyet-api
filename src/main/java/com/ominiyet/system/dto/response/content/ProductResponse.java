package com.ominiyet.system.dto.response.content;

import com.ominiyet.system.entity.content.Product;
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
public class ProductResponse {

    private UUID id;
    private String slug;
    private String name;
    private String categorySlug;
    private String categoryName;
    private String tag;
    private String badge;
    private String origin;
    private String description;
    private String imageUrl;
    private String galleryImages;
    private String inquiryMessage;
    private Integer displayOrder;
    private boolean isActive;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public static ProductResponse fromEntity(Product entity) {
        if (entity == null) return null;
        return ProductResponse.builder()
                .id(entity.getId())
                .slug(entity.getSlug())
                .name(entity.getName())
                .categorySlug(entity.getCategorySlug())
                .categoryName(entity.getCategoryName())
                .tag(entity.getTag())
                .badge(entity.getBadge())
                .origin(entity.getOrigin())
                .description(entity.getDescription())
                .imageUrl(entity.getImageUrl())
                .galleryImages(entity.getGalleryImages())
                .inquiryMessage(entity.getInquiryMessage())
                .displayOrder(entity.getDisplayOrder())
                .isActive(entity.isActive())
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                .build();
    }
}
