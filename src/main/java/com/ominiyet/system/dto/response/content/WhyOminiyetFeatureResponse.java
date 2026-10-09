package com.ominiyet.system.dto.response.content;

import lombok.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class WhyOminiyetFeatureResponse {

    private UUID id;
    private String title;
    private String description;
    private String icon;
    private String iconBg;
    private String iconColor;
    private Integer displayOrder;
    private boolean active;
    private boolean isActive;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
