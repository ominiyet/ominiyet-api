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
    name = "destinations",
    indexes = {
        @Index(name = "idx_dest_slug", columnList = "slug", unique = true),
        @Index(name = "idx_dest_display_order", columnList = "display_order"),
        @Index(name = "idx_dest_is_active", columnList = "is_active"),
        @Index(name = "idx_dest_region", columnList = "region")
    }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Destination {

    @Id
    @GeneratedValue
    @UuidGenerator
    @JdbcTypeCode(SqlTypes.VARCHAR)
    @Column(name = "id", updatable = false, nullable = false, length = 36)
    private UUID id;

    @Column(name = "slug", nullable = false, unique = true, length = 100)
    private String slug;

    @Column(name = "name", nullable = false, length = 255)
    private String name;

    @Column(name = "region", nullable = false, length = 50)
    private String region;

    @Column(name = "region_label", length = 100)
    private String regionLabel;

    @Column(name = "tag", nullable = false, length = 255)
    private String tag;

    @Column(name = "sub", nullable = false, length = 500)
    private String sub;

    @Column(name = "badge_text", length = 100)
    private String badgeText;

    @Column(name = "badge_icon", length = 50)
    private String badgeIcon;

    @Column(name = "image_url", nullable = false, length = 2048)
    private String imageUrl;

    @Lob
    @Column(name = "gallery_images", columnDefinition = "TEXT")
    private String galleryImages;

    @Column(name = "youtube_video_url", length = 2048)
    private String youtubeVideoUrl;

    @Builder.Default
    @Column(name = "is_large", nullable = false)
    private boolean isLarge = false;

    // --- Foreigner Traveler Information Fields ---

    @Lob
    @Column(name = "overview", columnDefinition = "TEXT")
    private String overview;

    @Column(name = "best_months", length = 100)
    private String bestMonths;

    @Column(name = "recommended_duration", length = 100)
    private String recommendedDuration;

    @Column(name = "distance_from_villa", length = 255)
    private String distanceFromVilla;

    @Lob
    @Column(name = "ticket_info", columnDefinition = "TEXT")
    private String ticketInfo;

    @Lob
    @Column(name = "dress_code", columnDefinition = "TEXT")
    private String dressCode;

    @Lob
    @Column(name = "packing_tips", columnDefinition = "TEXT")
    private String packingTips;

    @Lob
    @Column(name = "highlights", columnDefinition = "TEXT")
    private String highlights;

    @Lob
    @Column(name = "villa_experience", columnDefinition = "TEXT")
    private String villaExperience;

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
