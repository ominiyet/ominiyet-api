package com.ominiyet.system.dto.response.content;

import com.ominiyet.system.entity.content.HeroSlide;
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
public class HeroSlideResponse {

    private UUID id;
    private String imageUrl;
    private String location;
    private String label;
    private String subTitle;
    private Integer displayOrder;
    private boolean isActive;

    private String primaryButtonText;
    private String primaryButtonLink;
    private boolean showPrimaryButton;

    private String secondaryButtonText;
    private String secondaryButtonLink;
    private boolean showSecondaryButton;

    private String destinationName;
    private String destinationImage;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public static HeroSlideResponse fromEntity(HeroSlide entity) {
        if (entity == null) return null;
        return HeroSlideResponse.builder()
                .id(entity.getId())
                .imageUrl(entity.getImageUrl())
                .location(entity.getLocation())
                .label(entity.getLabel())
                .subTitle(entity.getSubTitle())
                .displayOrder(entity.getDisplayOrder())
                .isActive(entity.isActive())
                .primaryButtonText(entity.getPrimaryButtonText())
                .primaryButtonLink(entity.getPrimaryButtonLink())
                .showPrimaryButton(entity.isShowPrimaryButton())
                .secondaryButtonText(entity.getSecondaryButtonText())
                .secondaryButtonLink(entity.getSecondaryButtonLink())
                .showSecondaryButton(entity.isShowSecondaryButton())
                .destinationName(entity.getDestinationName())
                .destinationImage(entity.getDestinationImage())
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                .build();
    }
}
