package com.ominiyet.system.dto.response.content;

import com.ominiyet.system.entity.content.GalleryImage;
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
public class GalleryImageResponse {

    private UUID id;
    private String imageUrl;
    private String title;
    private String category;
    private Integer displayOrder;
    private boolean isActive;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public static GalleryImageResponse fromEntity(GalleryImage entity) {
        if (entity == null) return null;
        return GalleryImageResponse.builder()
                .id(entity.getId())
                .imageUrl(entity.getImageUrl())
                .title(entity.getTitle())
                .category(entity.getCategory())
                .displayOrder(entity.getDisplayOrder())
                .isActive(entity.isActive())
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                .build();
    }
}
