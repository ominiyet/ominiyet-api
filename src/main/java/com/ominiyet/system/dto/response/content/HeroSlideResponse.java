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
    private String mobileImageUrl;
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

    private String whatsappText;
    private String whatsappLink;
    private boolean showWhatsapp;

    private String telegramText;
    private String telegramLink;
    private boolean showTelegram;

    private String destinationName;
    private String destinationImage;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public static HeroSlideResponse fromEntity(HeroSlide entity) {
        if (entity == null) return null;
        String waLink = entity.getWhatsappLink();
        if (waLink == null || waLink.isBlank()) {
            waLink = entity.getSecondaryButtonLink();
        }
        if (waLink == null || waLink.isBlank()) {
            waLink = "https://wa.me/94706459413";
        }
        String waText = entity.getWhatsappText();
        if (waText == null || waText.isBlank()) {
            waText = entity.getSecondaryButtonText() != null ? entity.getSecondaryButtonText() : "WhatsApp";
        }
        String tgLink = entity.getTelegramLink();
        if (tgLink == null || tgLink.isBlank()) {
            tgLink = "https://t.me/+94706459413";
        }
        String tgText = entity.getTelegramText();
        if (tgText == null || tgText.isBlank()) {
            tgText = "Telegram";
        }

        // Fallback to showSecondaryButton if newly added columns haven't been saved yet
        boolean showWa = entity.isShowWhatsapp() || entity.isShowSecondaryButton();
        boolean showTg = entity.isShowTelegram() || (entity.isShowSecondaryButton() && tgLink != null && !tgLink.isBlank());

        return HeroSlideResponse.builder()
                .id(entity.getId())
                .imageUrl(entity.getImageUrl())
                .mobileImageUrl(entity.getMobileImageUrl())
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
                .whatsappText(waText)
                .whatsappLink(waLink)
                .showWhatsapp(showWa)
                .telegramText(tgText)
                .telegramLink(tgLink)
                .showTelegram(showTg)
                .destinationName(entity.getDestinationName())
                .destinationImage(entity.getDestinationImage())
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                .build();
    }
}
