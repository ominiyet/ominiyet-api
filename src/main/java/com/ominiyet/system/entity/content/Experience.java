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
    name = "experiences",
    indexes = {
        @Index(name = "idx_exp_slug", columnList = "slug", unique = true),
        @Index(name = "idx_exp_display_order", columnList = "display_order"),
        @Index(name = "idx_exp_is_active", columnList = "is_active")
    }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Experience {

    @Id
    @GeneratedValue
    @UuidGenerator
    @JdbcTypeCode(SqlTypes.VARCHAR)
    @Column(name = "id", updatable = false, nullable = false, length = 36)
    private UUID id;

    @Column(name = "slug", nullable = false, unique = true, length = 100)
    private String slug;

    @Column(name = "icon", nullable = false, length = 50)
    private String icon; // e.g. "🦁", "🚂", "🐋", "🏛️"

    @Column(name = "title", nullable = false, length = 255)
    private String title; // e.g. "Wildlife Safari"

    @Column(name = "description", nullable = false, length = 1000)
    private String description;

    @Column(name = "badge", length = 100)
    private String badge; // e.g. "8 safari packages available"

    @Column(name = "image_url", nullable = false, length = 2048)
    private String imageUrl; // Cloudflare R2 URL

    @Column(name = "gallery_images", columnDefinition = "TEXT")
    private String galleryImages;

    @Column(name = "youtube_video_url", length = 1024)
    private String youtubeVideoUrl; // Strictly YouTube view

    @Lob
    @Column(name = "details", columnDefinition = "TEXT")
    private String details; // Foreigner tourist guide: what to expect, packing, best season, permits

    @Column(name = "target_link", length = 500)
    private String targetLink; // e.g. "/activities?category=wildlife"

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
