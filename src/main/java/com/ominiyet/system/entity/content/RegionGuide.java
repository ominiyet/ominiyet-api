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
    name = "region_guides",
    indexes = {
        @Index(name = "idx_rg_slug", columnList = "slug", unique = true),
        @Index(name = "idx_rg_display_order", columnList = "display_order"),
        @Index(name = "idx_rg_is_active", columnList = "is_active")
    }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RegionGuide {

    @Id
    @GeneratedValue
    @UuidGenerator
    @JdbcTypeCode(SqlTypes.VARCHAR)
    @Column(name = "id", updatable = false, nullable = false, length = 36)
    private UUID id;

    @Column(name = "slug", nullable = false, unique = true, length = 100)
    private String slug; // e.g. "colombo", "cultural-triangle"

    @Column(name = "name", nullable = false, length = 255)
    private String name; // e.g. "Colombo & West Coast"

    @Column(name = "province", nullable = false, length = 100)
    private String province; // e.g. "Western Province"

    @Column(name = "subtitle", nullable = false, length = 500)
    private String subtitle; // e.g. "Temples, colonial fort & coastal vibrance"

    @Column(name = "days", nullable = false, length = 50)
    private String days; // e.g. "1–2 Days"

    @Column(name = "icon", nullable = false, length = 50)
    private String icon; // e.g. "Building2", "Landmark", "Trees", "Palmtree"

    @Column(name = "associated_district_ids", length = 1000)
    private String associatedDistrictIds; // Comma-separated: "colombo,gampaha,kalutara"

    @Column(name = "pin_x")
    private Double pinX; // e.g. 75

    @Column(name = "pin_y")
    private Double pinY; // e.g. 590

    @Column(name = "pin_label", length = 100)
    private String pinLabel; // e.g. "Colombo"

    @Lob
    @Column(name = "overview", columnDefinition = "TEXT")
    private String overview;

    @Column(name = "tags", length = 1000)
    private String tags; // Comma-separated: "Historic Temples,Street Food,Oceanfront,Shopping"

    @Lob
    @Column(name = "destinations_json", columnDefinition = "TEXT")
    private String destinationsJson; // JSON array of DestinationItemDto

    @Column(name = "youtube_video_url", length = 1024)
    private String youtubeVideoUrl;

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
