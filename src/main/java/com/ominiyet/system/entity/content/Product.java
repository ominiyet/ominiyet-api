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
    name = "products",
    indexes = {
        @Index(name = "idx_product_slug", columnList = "slug", unique = true),
        @Index(name = "idx_product_category", columnList = "category_slug"),
        @Index(name = "idx_product_display_order", columnList = "display_order"),
        @Index(name = "idx_product_is_active", columnList = "is_active")
    }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Product {

    @Id
    @GeneratedValue
    @UuidGenerator
    @JdbcTypeCode(SqlTypes.VARCHAR)
    @Column(name = "id", updatable = false, nullable = false, length = 36)
    private UUID id;

    @Column(name = "slug", nullable = false, unique = true, length = 120)
    private String slug;

    @Column(name = "name", nullable = false, length = 255)
    private String name;

    @Column(name = "category_slug", nullable = false, length = 100)
    private String categorySlug; // e.g. tea, spices, ayurveda, gems, crafts

    @Column(name = "category_name", length = 150)
    private String categoryName;

    @Column(name = "tag", length = 100)
    private String tag; // e.g. Highland Harvest, Pure Cinnamomum Verum

    @Column(name = "badge", length = 100)
    private String badge; // e.g. Master Selection, Export Quality

    @Column(name = "origin", length = 150)
    private String origin; // e.g. Nuwara Eliya · 6,000 ft, Mirissa Organic Groves

    @Lob
    @Column(name = "description", columnDefinition = "TEXT")
    private String description;

    @Column(name = "image_url", nullable = false, length = 2048)
    private String imageUrl;

    @Lob
    @Column(name = "gallery_images", columnDefinition = "TEXT")
    private String galleryImages; // Comma-separated or JSON list of image URLs

    @Column(name = "inquiry_message", length = 500)
    private String inquiryMessage; // Optional custom WhatsApp pre-fill text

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
