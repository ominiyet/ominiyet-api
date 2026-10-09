package com.ominiyet.system.dto.response.content;

import com.ominiyet.system.entity.content.Experience;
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
public class ExperienceResponse {

    private UUID id;
    private String slug;
    private String icon;
    private String title;
    private String description;
    private String badge;
    private String imageUrl;
    private String galleryImages;
    private String youtubeVideoUrl;
    private String details;
    private String targetLink;
    private Integer displayOrder;
    private boolean isActive;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public static ExperienceResponse fromEntity(Experience entity) {
        if (entity == null) return null;
        return ExperienceResponse.builder()
                .id(entity.getId())
                .slug(entity.getSlug())
                .icon(entity.getIcon())
                .title(entity.getTitle())
                .description(entity.getDescription())
                .badge(entity.getBadge())
                .imageUrl(entity.getImageUrl())
                .galleryImages(entity.getGalleryImages())
                .youtubeVideoUrl(entity.getYoutubeVideoUrl())
                .details(entity.getDetails())
                .targetLink(entity.getTargetLink())
                .displayOrder(entity.getDisplayOrder())
                .isActive(entity.isActive())
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                .build();
    }
}
