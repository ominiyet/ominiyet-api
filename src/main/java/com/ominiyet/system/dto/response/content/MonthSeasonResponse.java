package com.ominiyet.system.dto.response.content;

import com.ominiyet.system.entity.content.MonthSeason;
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
public class MonthSeasonResponse {

    private UUID id;
    private String monthCode;
    private String monthName;
    private String iconType;
    private String temp;
    private String rain;
    private String status;
    private String badge;
    private String climateGuide;
    private Integer displayOrder;
    private boolean isActive;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public static MonthSeasonResponse fromEntity(MonthSeason entity) {
        if (entity == null) return null;
        return MonthSeasonResponse.builder()
                .id(entity.getId())
                .monthCode(entity.getMonthCode())
                .monthName(entity.getMonthName())
                .iconType(entity.getIconType())
                .temp(entity.getTemp())
                .rain(entity.getRain())
                .status(entity.getStatus())
                .badge(entity.getBadge())
                .climateGuide(entity.getClimateGuide())
                .displayOrder(entity.getDisplayOrder())
                .isActive(entity.isActive())
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                .build();
    }
}
