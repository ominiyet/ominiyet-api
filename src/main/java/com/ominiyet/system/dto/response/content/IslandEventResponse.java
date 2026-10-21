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
    private java.time.LocalDate eventDate;
    private java.time.LocalDate endDate;
    private String category;
    private String badgeText;
    private String icon;
    private String description;
    private String location;
    private String imageUrl;
    private String youtubeVideoUrl;
    private String details;
    private Integer displayOrder;
    @com.fasterxml.jackson.annotation.JsonProperty("active")
    private boolean active;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    @com.fasterxml.jackson.annotation.JsonProperty("isActive")
    public boolean getIsActive() {
        return this.active;
    }

    public static IslandEventResponse fromEntity(IslandEvent entity) {
        if (entity == null) return null;
        return IslandEventResponse.builder()
                .id(entity.getId())
                .slug(entity.getSlug())
                .title(entity.getTitle())
                .dateText(entity.getDateText())
                .eventDate(entity.getEventDate())
                .endDate(entity.getEndDate())
                .category(entity.getCategory())
                .badgeText(entity.getBadgeText())
                .icon(entity.getIcon())
                .description(entity.getDescription())
                .location(entity.getLocation())
                .imageUrl(entity.getImageUrl())
                .youtubeVideoUrl(entity.getYoutubeVideoUrl())
                .details(entity.getDetails())
                .displayOrder(entity.getDisplayOrder())
                .active(entity.isActive())
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                .build();
    }
}
