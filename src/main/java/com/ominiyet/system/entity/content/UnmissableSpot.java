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
    name = "unmissable_spots",
    indexes = {
        @Index(name = "idx_spot_display_order", columnList = "display_order"),
        @Index(name = "idx_spot_is_active",     columnList = "is_active")
    }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UnmissableSpot {

    @Id
    @GeneratedValue
    @UuidGenerator
    @JdbcTypeCode(SqlTypes.VARCHAR)
    @Column(name = "id", updatable = false, nullable = false, length = 36)
    private UUID id;

    @Column(name = "spot_number", nullable = false, length = 10)
    private String spotNumber; // e.g. "01", "02", "03"

    @Column(name = "tag", nullable = false, length = 100)
    private String tag; // e.g. "Best Train Journey on Earth"

    @Column(name = "title", nullable = false, length = 255)
    private String title; // e.g. "Ella & Hill Country"

    @Lob
    @Column(name = "sub", columnDefinition = "TEXT")
    private String sub; // Description

    @Column(name = "image_url", nullable = false, length = 2048)
    private String imageUrl; // Cloudflare R2 uploaded image

    @Column(name = "badge_text", length = 50)
    private String badgeText; // e.g. "Trending", "UNESCO", "Whale Season"

    @Column(name = "badge_color", length = 20)
    private String badgeColor; // e.g. "green", "amber", "orange", "teal"

    @Column(name = "link", length = 500)
    private String link; // e.g. "/destinations/ella"

    @Column(name = "destination_slug", length = 100)
    private String destinationSlug; // e.g. "ella"

    @Column(name = "youtube_video_url", length = 1024)
    private String youtubeVideoUrl; // Optional YouTube view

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
