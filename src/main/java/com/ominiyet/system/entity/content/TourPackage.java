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
    name = "tour_packages",
    indexes = {
        @Index(name = "idx_pkg_slug", columnList = "slug", unique = true),
        @Index(name = "idx_pkg_category", columnList = "category"),
        @Index(name = "idx_pkg_display_order", columnList = "display_order"),
        @Index(name = "idx_pkg_is_active", columnList = "is_active")
    }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TourPackage {

    @Id
    @GeneratedValue
    @UuidGenerator
    @JdbcTypeCode(SqlTypes.VARCHAR)
    @Column(name = "id", updatable = false, nullable = false, length = 36)
    private UUID id;

    @Column(name = "slug", nullable = false, unique = true, length = 100)
    private String slug;

    @Column(name = "title", nullable = false, length = 255)
    private String title; // e.g. "Cultural Triangle & Hill Country Explorer"

    @Column(name = "category", nullable = false, length = 50)
    private String category; // e.g. "cultural", "beach", "wildlife", "honeymoon", "adventure"

    @Column(name = "badge_text", length = 50)
    private String badgeText; // e.g. "★ Bestseller", "Popular"

    @Column(name = "badge_color", length = 20)
    private String badgeColor; // e.g. "amber", "teal", "blue"

    @Column(name = "image_url", nullable = false, length = 2048)
    private String imageUrl; // Cloudflare R2 URL

    @Column(name = "gallery_images", columnDefinition = "TEXT")
    private String galleryImages; // Comma-separated R2 URLs

    @Column(name = "meta", nullable = false, length = 100)
    private String meta; // e.g. "📅 7D / 6N · 👥 2–12 Pax · 🚗 Private"

    @Column(name = "inclusions", nullable = false, length = 500)
    private String inclusions; // e.g. "🏨 Hotel, 🍳 Breakfast, 🧭 Guide, 🎟️ Entrances"

    @Lob
    @Column(name = "description", columnDefinition = "TEXT")
    private String description;

    @Column(name = "price", nullable = false, length = 50)
    private String price; // e.g. "$680"

    @Column(name = "price_per", nullable = false, length = 50)
    private String pricePer; // e.g. "/ person"

    @Column(name = "youtube_video_url", length = 1024)
    private String youtubeVideoUrl; // Strictly YouTube tour preview

    @Lob
    @Column(name = "itinerary_details", columnDefinition = "TEXT")
    private String itineraryDetails; // Foreigner full itinerary: Day-by-Day schedule, hotel tiers, private chauffeur info

    @Builder.Default
    @Column(name = "display_order", nullable = false)
    private Integer displayOrder = 1;

    @Builder.Default
    @Column(name = "is_active", nullable = false)
    private boolean isActive = true;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
}
