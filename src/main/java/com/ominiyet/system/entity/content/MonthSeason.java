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
    name = "month_seasons",
    indexes = {
        @Index(name = "idx_season_month_code", columnList = "month_code", unique = true),
        @Index(name = "idx_season_display_order", columnList = "display_order"),
        @Index(name = "idx_season_is_active", columnList = "is_active")
    }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MonthSeason {

    @Id
    @GeneratedValue
    @UuidGenerator
    @JdbcTypeCode(SqlTypes.VARCHAR)
    @Column(name = "id", updatable = false, nullable = false, length = 36)
    private UUID id;

    @Column(name = "month_code", nullable = false, unique = true, length = 10)
    private String monthCode; // JAN, FEB, MAR, ...

    @Column(name = "month_name", nullable = false, length = 50)
    private String monthName; // January, February, ...

    @Column(name = "icon_type", nullable = false, length = 50)
    private String iconType; // sun, cloud-sun, cloud-rain, cloud-sun-rain

    @Column(name = "temp", nullable = false, length = 20)
    private String temp; // e.g. "28°C"

    @Column(name = "rain", nullable = false, length = 50)
    private String rain; // e.g. "Low rain", "Wet season", "East coast dry"

    @Column(name = "status", nullable = false, length = 20)
    private String status; // best, good, average

    @Column(name = "badge", length = 20)
    private String badge; // BEST, GOOD, EAST, or null

    @Lob
    @Column(name = "climate_guide", columnDefinition = "TEXT")
    private String climateGuide; // Foreign tourist climate advice: where to go this month, sea conditions, packing essentials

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
