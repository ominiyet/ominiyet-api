package com.ominiyet.system.entity.vehicle;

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
    name = "airport_transfers",
    indexes = {
        @Index(name = "idx_at_display_order", columnList = "display_order"),
        @Index(name = "idx_at_is_active", columnList = "is_active")
    }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AirportTransfer {

    @Id
    @GeneratedValue
    @UuidGenerator
    @JdbcTypeCode(SqlTypes.VARCHAR)
    @Column(name = "id", updatable = false, nullable = false, length = 36)
    private UUID id;

    @Column(name = "destination", nullable = false, length = 150)
    private String destination; // e.g. "Colombo City Center", "Galle Fort / Unawatuna (Ominiyet Villa)"

    @Column(name = "approx_time", nullable = false, length = 80)
    private String approxTime; // e.g. "45 mins", "1 hr 45 mins"

    @Column(name = "sedan_rate", nullable = false)
    private Double sedanRate; // e.g. 30.0

    @Column(name = "van_rate", nullable = false)
    private Double vanRate; // e.g. 45.0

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
