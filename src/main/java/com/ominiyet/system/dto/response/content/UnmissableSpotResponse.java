package com.ominiyet.system.dto.response.content;

import com.ominiyet.system.entity.content.UnmissableSpot;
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
public class UnmissableSpotResponse {

    private UUID id;
    private String spotNumber;
    private String tag;
    private String title;
    private String sub;
    private String imageUrl;
    private String badgeText;
    private String badgeColor;
    private String link;
    private String destinationSlug;
    private String youtubeVideoUrl;
    private Integer displayOrder;
    private boolean isActive;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public static UnmissableSpotResponse fromEntity(UnmissableSpot entity) {
        if (entity == null) return null;
        return UnmissableSpotResponse.builder()
                .id(entity.getId())
                .spotNumber(entity.getSpotNumber())
                .tag(entity.getTag())
                .title(entity.getTitle())
                .sub(entity.getSub())
                .imageUrl(entity.getImageUrl())
                .badgeText(entity.getBadgeText())
                .badgeColor(entity.getBadgeColor())
                .link(entity.getLink())
                .destinationSlug(entity.getDestinationSlug())
                .youtubeVideoUrl(entity.getYoutubeVideoUrl())
                .displayOrder(entity.getDisplayOrder())
                .isActive(entity.isActive())
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                .build();
    }
}
