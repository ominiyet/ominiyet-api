package com.ominiyet.system.dto.request.content;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class HeroSettingRequest {

    /**
     * "SLIDER" or "VIDEO"
     */
    @Builder.Default
    private String heroMode = "SLIDER";

    private String videoDesktopUrl;
    private String videoMobileUrl;

    @Builder.Default
    private String videoLocation = "UNAWATUNA · SRI LANKA";

    @Builder.Default
    private String videoTitle = "Barefoot Luxury by the Indian Ocean";

    @Builder.Default
    private String videoSubTitle = "Wake to turquoise waters, golden sunsets, and private sanctuary at Ominiyet Villa.";

    @Builder.Default
    private String videoPrimaryButtonText = "Browse Packages";

    @Builder.Default
    private String videoPrimaryButtonLink = "#packages";

    @Builder.Default
    private Boolean videoShowPrimaryButton = true;

    @Builder.Default
    private String videoSecondaryButtonText = "Chat on WhatsApp";

    @Builder.Default
    private String videoSecondaryButtonLink = "https://wa.me/94706459413";

    @Builder.Default
    private Boolean videoShowSecondaryButton = true;

    private String videoWhatsappText;
    private String videoWhatsappLink;
    private Boolean videoShowWhatsapp;

    private String videoTelegramText;
    private String videoTelegramLink;
    private Boolean videoShowTelegram;
}
