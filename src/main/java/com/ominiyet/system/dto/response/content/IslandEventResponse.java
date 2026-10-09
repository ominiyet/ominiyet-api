package com.ominiyet.system.dto.response.content;

import com.ominiyet.system.entity.content.IslandEvent;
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
public class IslandEventResponse {

    private UUID id;
    private String slug;
    private String title;
    private String dateText;
    private String badgeText;
    private String icon;
    private String description;
    private String location;
    private String imageUrl;
    private String youtubeVideoUrl;
    private String details;
    private Integer displayOrder;
    private boolean isActive;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public static IslandEventResponse fromEntity(IslandEvent entity) {
        if (entity == null) return null;
        return IslandEventResponse.builder()
                .id(entity.getId())
                .slug(entity.getSlug())
                .title(entity.getTitle())
                .dateText(entity.getDateText())
                .badgeText(entity.getBadgeText())
                .icon(entity.getIcon())
                .description(entity.getDescription())
                .location(entity.getLocation())
                .imageUrl(entity.getImageUrl())
                .youtubeVideoUrl(entity.getYoutubeVideoUrl())
                .details(entity.getDetails())
                .displayOrder(entity.getDisplayOrder())
                .isActive(entity.isActive())
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                .build();
    }
}
