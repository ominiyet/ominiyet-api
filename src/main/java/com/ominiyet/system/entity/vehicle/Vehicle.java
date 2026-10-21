package com.ominiyet.system.entity.vehicle;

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
    name = "vehicles",
    indexes = {
        @Index(name = "idx_veh_slug", columnList = "slug", unique = true),
        @Index(name = "idx_veh_category", columnList = "category"),
        @Index(name = "idx_veh_display_order", columnList = "display_order"),
        @Index(name = "idx_veh_is_active", columnList = "is_active")
    }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Vehicle {

    @Id
    @GeneratedValue
    @UuidGenerator
    @JdbcTypeCode(SqlTypes.VARCHAR)
    @Column(name = "id", updatable = false, nullable = false, length = 36)
    private UUID id;

    @Column(name = "slug", nullable = false, unique = true, length = 100)
    private String slug;

    @Column(name = "category", nullable = false, length = 100)
    private String category; // e.g. "Sedan · Economy & Hybrid", "SUV · Premium Crossover"

    @Column(name = "name", nullable = false, length = 150)
    private String name; // e.g. "Toyota Prius / Honda Grace"

    @Column(name = "model", length = 150)
    private String model; // e.g. "Late-model Hybrid Sedan"

    @Column(name = "image_url", nullable = false, length = 2048)
    private String imageUrl;

    @Column(name = "passengers", nullable = false, length = 50)
    private String passengers; // e.g. "1–3 Pax" or "1 – 3 Passengers"

    @Column(name = "luggage", length = 50)
    private String luggage; // e.g. "2 Large + 2 Small Bags"

    @Column(name = "rate_per_day", nullable = false)
    private Double ratePerDay; // e.g. 35.0, 55.0, 75.0, 120.0

    @Column(name = "badge", length = 80)
    private String badge; // e.g. "Most Popular", "Ideal for Hill Country"

    @Lob
    @Column(name = "description", columnDefinition = "TEXT")
    private String description;

    @Column(name = "specs", length = 500)
    private String specs; // Comma-separated: "1–3 Pax, A/C, WiFi, Insured"

    @Lob
    @Column(name = "features", columnDefinition = "TEXT")
    private String features; // Comma-separated or newline-separated features/inclusions

    @Lob
    @Column(name = "not_allowed_things", columnDefinition = "TEXT")
    private String notAllowedThings; // Comma-separated or newline-separated restrictions/rules

    @Lob
    @Column(name = "gallery_images", columnDefinition = "TEXT")
    private String galleryImages; // Comma or newline-separated URLs

    @Column(name = "video_url", length = 2048)
    private String videoUrl; // Walkthrough video URL

    @Column(name = "recommended_for", length = 255)
    private String recommendedFor;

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
