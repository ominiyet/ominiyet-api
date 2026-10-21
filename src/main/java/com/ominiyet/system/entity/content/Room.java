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
    name = "rooms",
    indexes = {
        @Index(name = "idx_room_slug", columnList = "slug", unique = true),
        @Index(name = "idx_room_display_order", columnList = "display_order"),
        @Index(name = "idx_room_is_active", columnList = "is_active"),
        @Index(name = "idx_room_type", columnList = "room_type")
    }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Room {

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

    @Column(name = "sub_title", length = 500)
    private String subTitle;

    @Column(name = "room_type", length = 100)
    private String roomType;

    @Column(name = "price", length = 50)
    private String price;

    @Column(name = "period", length = 50)
    private String period;

    @Column(name = "guests", length = 100)
    private String guests;

    @Column(name = "max_adults")
    private Integer maxAdults;

    @Column(name = "max_children")
    private Integer maxChildren;

    @Column(name = "size", length = 50)
    private String size;

    @Column(name = "bed_configuration", length = 255)
    private String bedConfiguration;

    @Column(name = "primary_image", nullable = false, length = 2048)
    private String primaryImage;

    @Lob
    @Column(name = "gallery_images", columnDefinition = "TEXT")
    private String galleryImages;

    @Column(name = "video_url", length = 2048)
    private String videoUrl;

    @Lob
    @Column(name = "features", columnDefinition = "TEXT")
    private String features;

    @Lob
    @Column(name = "not_allowed_things", columnDefinition = "TEXT")
    private String notAllowedThings;

    @Lob
    @Column(name = "overview", columnDefinition = "TEXT")
    private String overview;

    @Column(name = "display_order", nullable = false)
    @Builder.Default
    private Integer displayOrder = 0;

    @Column(name = "is_active", nullable = false)
    @Builder.Default
    private boolean active = true;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
}
