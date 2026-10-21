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
@Table(
    name = "hero_slides",
    indexes = {
        @Index(name = "idx_hero_display_order", columnList = "display_order"),
        @Index(name = "idx_hero_is_active",     columnList = "is_active")
    }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class HeroSlide {

    @Id
    @GeneratedValue
    @UuidGenerator
    @JdbcTypeCode(SqlTypes.VARCHAR)
    @Column(name = "id", updatable = false, nullable = false, length = 36)
    private UUID id;

    @Column(name = "image_url", nullable = false, length = 2048)
    private String imageUrl;

    @Column(name = "mobile_image_url", length = 2048)
    private String mobileImageUrl;

    @Column(name = "location", nullable = false, length = 255)
    private String location;

    @Column(name = "label", nullable = false, length = 255)
    private String label;

    @Column(name = "sub_title", length = 2000)
    private String subTitle;

    @Builder.Default
    @Column(name = "display_order", nullable = false)
    private Integer displayOrder = 1;

    @Builder.Default
    @Column(name = "is_active", nullable = false)
    private boolean isActive = true;

    // ── Primary Button (e.g., Browse Packages) ───────────────────────────
    @Builder.Default
    @Column(name = "primary_button_text", length = 100)
    private String primaryButtonText = "Browse Packages";

    @Builder.Default
    @Column(name = "primary_button_link", length = 500)
    private String primaryButtonLink = "#packages";

    @Builder.Default
    @Column(name = "show_primary_button", nullable = false)
    private boolean showPrimaryButton = true;

    // ── Secondary Button (e.g., Chat on WhatsApp) ─────────────────────────
    @Builder.Default
    @Column(name = "secondary_button_text", length = 100)
    private String secondaryButtonText = "Chat on WhatsApp";

    @Builder.Default
    @Column(name = "secondary_button_link", length = 500)
    private String secondaryButtonLink = "https://wa.me/94706459413";

    @Builder.Default
    @Column(name = "show_secondary_button", nullable = false)
    private boolean showSecondaryButton = true;

    // ── Dedicated WhatsApp & Telegram Channels ──
    @Builder.Default
    @Column(name = "whatsapp_text", length = 100)
    private String whatsappText = "WhatsApp";

    @Builder.Default
    @Column(name = "whatsapp_link", length = 500)
    private String whatsappLink = "https://wa.me/94706459413";

    @Builder.Default
    @Column(name = "show_whatsapp", nullable = false)
    private boolean showWhatsapp = true;

    @Builder.Default
    @Column(name = "telegram_text", length = 100)
    private String telegramText = "Telegram";

    @Builder.Default
    @Column(name = "telegram_link", length = 500)
    private String telegramLink = "https://t.me/+94706459413";

    @Builder.Default
    @Column(name = "show_telegram", nullable = false)
    private boolean showTelegram = true;

    // ── Destination Sidebar Thumbnail ────────────────────────────────────
    @Column(name = "destination_name", length = 100)
    private String destinationName;

    @Column(name = "destination_image", length = 2048)
    private String destinationImage;

    // ── Timestamps ────────────────────────────────────────────────────────
    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
}
