package com.ominiyet.system.entity.content;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.annotations.UpdateTimestamp;
import org.hibernate.annotations.UuidGenerator;
import org.hibernate.type.SqlTypes;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "hero_settings")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class HeroSetting {

    @Id
    @GeneratedValue
    @UuidGenerator
    @JdbcTypeCode(SqlTypes.VARCHAR)
    @Column(name = "id", updatable = false, nullable = false, length = 36)
    private UUID id;

    /**
     * Hero presentation mode: "SLIDER" (image carousel) or "VIDEO" (cinematic background video)
     */
    @Builder.Default
    @Column(name = "hero_mode", nullable = false, length = 20)
    private String heroMode = "SLIDER";

    // ── Video Mode Settings ──────────────────────────────────────────────
    @Column(name = "video_desktop_url", length = 2048)
    private String videoDesktopUrl;

    @Column(name = "video_mobile_url", length = 2048)
    private String videoMobileUrl;

    @Builder.Default
    @Column(name = "video_location", length = 255)
    private String videoLocation = "UNAWATUNA · SRI LANKA";

    @Builder.Default
    @Column(name = "video_title", length = 255)
    private String videoTitle = "Barefoot Luxury by the Indian Ocean";

    @Builder.Default
    @Column(name = "video_sub_title", length = 2000)
    private String videoSubTitle = "Wake to turquoise waters, golden sunsets, and private sanctuary at Ominiyet Villa.";

    @Builder.Default
    @Column(name = "video_primary_button_text", length = 100)
    private String videoPrimaryButtonText = "Browse Packages";

    @Builder.Default
    @Column(name = "video_primary_button_link", length = 500)
    private String videoPrimaryButtonLink = "#packages";

    @Builder.Default
    @Column(name = "video_show_primary_button", nullable = false)
    private boolean videoShowPrimaryButton = true;

    @Builder.Default
    @Column(name = "video_secondary_button_text", length = 100)
    private String videoSecondaryButtonText = "Chat on WhatsApp";

    @Builder.Default
    @Column(name = "video_secondary_button_link", length = 500)
    private String videoSecondaryButtonLink = "https://wa.me/94706459413";

    @Builder.Default
    @Column(name = "video_show_secondary_button", nullable = false)
    private boolean videoShowSecondaryButton = true;

    // ── Dedicated WhatsApp & Telegram Contact Channels ──
    @Builder.Default
    @Column(name = "video_whatsapp_text", length = 100)
    private String videoWhatsappText = "WhatsApp";

    @Builder.Default
    @Column(name = "video_whatsapp_link", length = 500)
    private String videoWhatsappLink = "https://wa.me/94706459413";

    @Builder.Default
    @Column(name = "video_show_whatsapp", nullable = false)
    private boolean videoShowWhatsapp = true;

    @Builder.Default
    @Column(name = "video_telegram_text", length = 100)
    private String videoTelegramText = "Telegram";

    @Builder.Default
    @Column(name = "video_telegram_link", length = 500)
    private String videoTelegramLink = "https://t.me/+94706459413";

    @Builder.Default
    @Column(name = "video_show_telegram", nullable = false)
    private boolean videoShowTelegram = true;

    // ── Timestamps ────────────────────────────────────────────────────────
    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
}
