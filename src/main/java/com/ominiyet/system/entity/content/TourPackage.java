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
        @Index(name = "idx_pkg_display_order", columnList = "display_order"),
        @Index(name = "idx_pkg_is_active", columnList = "is_active"),
        @Index(name = "idx_pkg_category", columnList = "category")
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

    @Column(name = "slug", nullable = false, unique = true, length = 120)
    private String slug;

    @Column(name = "title", nullable = false, length = 255)
    private String title;

    @Column(name = "category", nullable = false, length = 50)
    private String category; // e.g. cultural, beach, wildlife, honeymoon, adventure

    @Column(name = "category_label", length = 100)
    private String categoryLabel;

    @Column(name = "badge_text", length = 100)
    private String badgeText;

    @Column(name = "badge_color", length = 50)
    private String badgeColor; // amber, teal, purple, blue, orange

    @Column(name = "days", nullable = false, length = 100)
    private String days; // e.g. 7 Days / 6 Nights

    @Column(name = "pax", length = 100)
    private String pax; // e.g. 2 – 8 Pax (Private)

    @Column(name = "vehicle_type", length = 255)
    private String vehicleType; // e.g. Private A/C Sedan or VIP Van

    @Column(name = "price", length = 100)
    private String price; // e.g. 680 or $680

    @Column(name = "price_per", length = 100)
    private String pricePer; // e.g. per person

    @Column(name = "image_url", nullable = false, length = 2048)
    private String imageUrl;

    @Lob
    @Column(name = "gallery_images", columnDefinition = "TEXT")
    private String galleryImages; // Comma-separated URLs or JSON

    @Column(name = "youtube_video_url", length = 2048)
    private String youtubeVideoUrl;

    @Column(name = "route", length = 500)
    private String route;

    @Lob
    @Column(name = "overview", columnDefinition = "TEXT")
    private String overview;

    @Lob
    @Column(name = "inclusions", columnDefinition = "TEXT")
    private String inclusions; // Newline or comma separated list

    @Lob
    @Column(name = "itinerary", columnDefinition = "TEXT")
    private String itinerary; // JSON array string or formatted steps

    @Column(name = "hotels", length = 500)
    private String hotels;

    // --- Geolocation ---
    @Column(name = "location_name", length = 255)
    private String locationName;

    @Column(name = "latitude")
    private Double latitude;

    @Column(name = "longitude")
    private Double longitude;

    // --- Sorting & Status ---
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
