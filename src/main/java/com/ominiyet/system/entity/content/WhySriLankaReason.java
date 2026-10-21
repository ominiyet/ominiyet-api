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
    name = "why_sri_lanka_reasons",
    indexes = {
        @Index(name = "idx_wsl_display_order", columnList = "display_order"),
        @Index(name = "idx_wsl_is_active",     columnList = "is_active")
    }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class WhySriLankaReason {

    @Id
    @GeneratedValue
    @UuidGenerator
    @JdbcTypeCode(SqlTypes.VARCHAR)
    @Column(name = "id", updatable = false, nullable = false, length = 36)
    private UUID id;

    @Column(name = "title", nullable = false, length = 255)
    private String title;

    @Column(name = "badge", length = 100)
    private String badge;

    @Column(name = "icon", nullable = false, length = 50)
    private String icon;

    @Column(name = "short_description", nullable = false, length = 1000)
    private String shortDescription;

    @Lob
    @Column(name = "full_description", columnDefinition = "TEXT")
    private String fullDescription;

    @Lob
    @Column(name = "property_details", columnDefinition = "TEXT")
    private String propertyDetails;

    @Column(name = "location_name", length = 255)
    private String locationName;

    @Column(name = "latitude")
    private Double latitude;

    @Column(name = "longitude")
    private Double longitude;

    @Column(name = "image_url", length = 2048)
    private String imageUrl;

    @Column(name = "video_url", length = 2048)
    private String videoUrl;

    @Lob
    @Column(name = "gallery_images", columnDefinition = "TEXT")
    private String galleryImages;

    @Column(name = "best_time_to_visit", length = 100)
    private String bestTimeToVisit;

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
