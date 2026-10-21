package com.ominiyet.system.dto.request.content;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class HeroSlideRequest {

    @NotBlank(message = "Image URL is required")
    private String imageUrl;

    private String mobileImageUrl;

    @NotBlank(message = "Location tag is required")
    private String location;

    @NotBlank(message = "Slide title/label is required")
    private String label;

    private String subTitle;

    @Builder.Default
    private Integer displayOrder = 1;

    @Builder.Default
    private Boolean isActive = true;

    // Primary Button
    @Builder.Default
    private String primaryButtonText = "Browse Packages";

    @Builder.Default
    private String primaryButtonLink = "#packages";

    @Builder.Default
    private Boolean showPrimaryButton = true;

    // Secondary Button
    @Builder.Default
    private String secondaryButtonText = "Chat on WhatsApp";

    @Builder.Default
    private String secondaryButtonLink = "https://wa.me/94706459413";

    @Builder.Default
    private Boolean showSecondaryButton = true;

    private String whatsappText;
    private String whatsappLink;
    private Boolean showWhatsapp;

    private String telegramText;
    private String telegramLink;
    private Boolean showTelegram;

    // Destination card
    private String destinationName;
    private String destinationImage;
}
