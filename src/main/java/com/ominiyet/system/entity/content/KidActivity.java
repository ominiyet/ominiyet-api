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
    name = "kid_activities",
    indexes = {
        @Index(name = "idx_kid_act_slug", columnList = "slug", unique = true),
        @Index(name = "idx_kid_act_display_order", columnList = "display_order"),
        @Index(name = "idx_kid_act_is_active", columnList = "is_active"),
        @Index(name = "idx_kid_act_category", columnList = "category")
    }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class KidActivity {

    @Id
    @GeneratedValue
    @UuidGenerator
    @JdbcTypeCode(SqlTypes.VARCHAR)
    @Column(name = "id", updatable = false, nullable = false, length = 36)
    private UUID id;

    @Column(name = "slug", nullable = false, unique = true, length = 150)
    private String slug;

    @Column(name = "title", nullable = false, length = 255)
    private String title;

    @Column(name = "sub_title", length = 500)
    private String subTitle;

    @Column(name = "category", length = 100)
    private String category; // e.g. "Wildlife & Nature", "Adventure & Watersports", "Culture & Crafts"

    @Column(name = "age_group", length = 100)
    private String ageGroup; // e.g. "All Ages", "Ages 3+", "Ages 5 – 12"

    @Column(name = "duration", length = 100)
    private String duration; // e.g. "2 Hours", "Half Day", "3 Hours"

    @Column(name = "location", length = 200)
    private String location; // e.g. "Habaraduwa · 10 mins from Villa"

    @Column(name = "price", length = 50)
    private String price; // e.g. "$25 / child" or "Complimentary"

    @Column(name = "badge", length = 100)
    private String badge; // e.g. "Most Loved by Kids", "100% Safe Waters"

    @Column(name = "primary_image", nullable = false, length = 2048)
    private String primaryImage;

    @Lob
    @Column(name = "gallery_images", columnDefinition = "TEXT")
    private String galleryImages; // Multi-photo URLs separated by newlines

    @Column(name = "video_url", length = 2048)
    private String videoUrl; // Walkthrough video URL or YouTube link

    @Lob
    @Column(name = "features", columnDefinition = "TEXT")
    private String features; // Features & Inclusions separated by newlines

    @Lob
    @Column(name = "not_allowed_things", columnDefinition = "TEXT")
    private String notAllowedThings; // Safety restrictions & house rules separated by newlines

    @Lob
    @Column(name = "overview", columnDefinition = "TEXT")
    private String overview;

    @Builder.Default
    @Column(name = "display_order", nullable = false)
    private Integer displayOrder = 1;

    @Builder.Default
    @Column(name = "is_active", nullable = false)
    private boolean active = true;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
}
