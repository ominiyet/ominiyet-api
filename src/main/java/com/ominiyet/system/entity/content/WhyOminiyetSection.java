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
@Table(name = "why_ominiyet_section")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class WhyOminiyetSection {

    @Id
    @GeneratedValue
    @UuidGenerator
    @JdbcTypeCode(SqlTypes.VARCHAR)
    @Column(name = "id", updatable = false, nullable = false, length = 36)
    private UUID id;

    @Column(name = "tagline", length = 100)
    @Builder.Default
    private String tagline = "WHY OMINIYET";

    @Column(name = "heading", nullable = false, length = 255)
    @Builder.Default
    private String heading = "We Don't Just Book Trips. We Craft Memories.";

    @Column(name = "subheading", length = 1000)
    @Builder.Default
    private String subheading = "Trusted by travellers from 40+ countries, our team lives and breathes Sri Lanka — and it shows in every itinerary we create.";

    @Column(name = "badge_years", length = 50)
    @Builder.Default
    private String badgeYears = "10+";

    @Column(name = "badge_title", length = 100)
    @Builder.Default
    private String badgeTitle = "Years of";

    @Column(name = "badge_subtitle", length = 100)
    @Builder.Default
    private String badgeSubtitle = "Island Expertise";

    @Column(name = "back_image_url", length = 2048)
    private String backImageUrl;

    @Column(name = "front_image_url", length = 2048)
    private String frontImageUrl;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
}
