package com.ominiyet.system.dto.response.content;

import com.ominiyet.system.entity.content.HeroSetting;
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
public class HeroSettingResponse {

    private UUID id;
    private String heroMode;

    private String videoDesktopUrl;
    private String videoMobileUrl;
    private String videoLocation;
    private String videoTitle;
    private String videoSubTitle;

    private String videoPrimaryButtonText;
    private String videoPrimaryButtonLink;
    private boolean videoShowPrimaryButton;

    private String videoSecondaryButtonText;
    private String videoSecondaryButtonLink;
    private boolean videoShowSecondaryButton;

    private String videoWhatsappText;
    private String videoWhatsappLink;
    private boolean videoShowWhatsapp;

    private String videoTelegramText;
    private String videoTelegramLink;
    private boolean videoShowTelegram;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public static HeroSettingResponse fromEntity(HeroSetting entity) {
        if (entity == null) return null;
        String waLink = entity.getVideoWhatsappLink();
        if (waLink == null || waLink.isBlank()) {
            waLink = entity.getVideoSecondaryButtonLink();
        }
        if (waLink == null || waLink.isBlank()) {
            waLink = "https://wa.me/94706459413";
        }
        String waText = entity.getVideoWhatsappText();
        if (waText == null || waText.isBlank()) {
            waText = entity.getVideoSecondaryButtonText() != null ? entity.getVideoSecondaryButtonText() : "WhatsApp";
        }
        String tgLink = entity.getVideoTelegramLink();
        if (tgLink == null || tgLink.isBlank()) {
            tgLink = "https://t.me/+94706459413";
        }
        String tgText = entity.getVideoTelegramText();
        if (tgText == null || tgText.isBlank()) {
            tgText = "Telegram";
        }

        // Fallback to videoShowSecondaryButton if newly added columns haven't been saved yet
        boolean showWa = entity.isVideoShowWhatsapp() || entity.isVideoShowSecondaryButton();
        boolean showTg = entity.isVideoShowTelegram() || (entity.isVideoShowSecondaryButton() && tgLink != null && !tgLink.isBlank());

        return HeroSettingResponse.builder()
                .id(entity.getId())
                .heroMode(entity.getHeroMode())
                .videoDesktopUrl(entity.getVideoDesktopUrl())
                .videoMobileUrl(entity.getVideoMobileUrl())
                .videoLocation(entity.getVideoLocation())
                .videoTitle(entity.getVideoTitle())
                .videoSubTitle(entity.getVideoSubTitle())
                .videoPrimaryButtonText(entity.getVideoPrimaryButtonText())
                .videoPrimaryButtonLink(entity.getVideoPrimaryButtonLink())
                .videoShowPrimaryButton(entity.isVideoShowPrimaryButton())
                .videoSecondaryButtonText(entity.getVideoSecondaryButtonText())
                .videoSecondaryButtonLink(entity.getVideoSecondaryButtonLink())
                .videoShowSecondaryButton(entity.isVideoShowSecondaryButton())
                .videoWhatsappText(waText)
                .videoWhatsappLink(waLink)
                .videoShowWhatsapp(showWa)
                .videoTelegramText(tgText)
                .videoTelegramLink(tgLink)
                .videoShowTelegram(showTg)
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                .build();
    }
}
