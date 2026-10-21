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
    name = "island_events",
    indexes = {
        @Index(name = "idx_event_slug", columnList = "slug", unique = true),
        @Index(name = "idx_event_display_order", columnList = "display_order"),
        @Index(name = "idx_event_is_active", columnList = "is_active")
    }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class IslandEvent {

    @Id
    @GeneratedValue
    @UuidGenerator
    @JdbcTypeCode(SqlTypes.VARCHAR)
    @Column(name = "id", updatable = false, nullable = false, length = 36)
    private UUID id;

    @Column(name = "slug", nullable = false, unique = true, length = 100)
    private String slug;

    @Column(name = "title", nullable = false, length = 255)
    private String title; // e.g. "Kandy Esala Perahera"

    @Column(name = "date_text", nullable = false, length = 100)
    private String dateText; // e.g. "July — August 2026"

    @Column(name = "badge_text", length = 50)
    private String badgeText; // e.g. "Upcoming"

    @Column(name = "icon", nullable = false, length = 50)
    private String icon; // e.g. "🕯️", "🌕", "🌊", "🎆", "🐘", "🎭"

    @Column(name = "description", nullable = false, length = 1000)
    private String description;

    @Column(name = "event_date")
    private java.time.LocalDate eventDate;

    @Column(name = "end_date")
    private java.time.LocalDate endDate;

    @Column(name = "category", length = 50)
    private String category; // e.g. "POYA", "FESTIVAL", "WILDLIFE", "HOLIDAY", "SURFING"

    @Column(name = "location", nullable = false, length = 255)
    private String location; // e.g. "Kandy · 10 Nights"

    @Column(name = "image_url", length = 2048)
    private String imageUrl; // Cloudflare R2 URL

    @Column(name = "youtube_video_url", length = 1024)
    private String youtubeVideoUrl; // Strictly YouTube view

    @Lob
    @Column(name = "details", columnDefinition = "TEXT")
    private String details; // Foreigner tourist guide: history, dress code, ticketing/seating, tips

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
