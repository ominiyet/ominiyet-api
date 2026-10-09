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
    name = "vehicle_bookings",
    indexes = {
        @Index(name = "idx_vb_booking_ref", columnList = "booking_ref", unique = true),
        @Index(name = "idx_vb_status", columnList = "status"),
        @Index(name = "idx_vb_created_at", columnList = "created_at")
    }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class VehicleBooking {

    @Id
    @GeneratedValue
    @UuidGenerator
    @JdbcTypeCode(SqlTypes.VARCHAR)
    @Column(name = "id", updatable = false, nullable = false, length = 36)
    private UUID id;

    @Column(name = "booking_ref", nullable = false, unique = true, length = 50)
    private String bookingRef; // e.g. "OMN-V-849201"

    @Column(name = "full_name", nullable = false, length = 150)
    private String fullName;

    @Column(name = "email", nullable = false, length = 150)
    private String email;

    @Column(name = "phone", nullable = false, length = 50)
    private String phone;

    @Column(name = "country", length = 80)
    private String country;

    @Column(name = "service_type", nullable = false, length = 50)
    @Builder.Default
    private String serviceType = "DAILY_RENTAL"; // DAILY_RENTAL or AIRPORT_TRANSFER

    @Column(name = "vehicle_name", nullable = false, length = 150)
    private String vehicleName; // e.g. "Toyota Prius / Honda Grace" or "Airport Transfer to Galle"

    @Column(name = "vehicle_slug", length = 100)
    private String vehicleSlug;

    @Column(name = "pickup_location", nullable = false, length = 150)
    private String pickupLocation;

    @Column(name = "dropoff_location", length = 150)
    private String dropoffLocation;

    @Column(name = "pickup_date", nullable = false, length = 50)
    private String pickupDate;

    @Column(name = "return_date", length = 50)
    private String returnDate;

    @Builder.Default
    @Column(name = "rental_days")
    private Integer rentalDays = 1;

    @Column(name = "rate_per_day")
    private Double ratePerDay;

    @Column(name = "estimated_total")
    private Double estimatedTotal;

    @Builder.Default
    @Column(name = "passengers_count")
    private Integer passengersCount = 2;

    @Column(name = "flight_number", length = 50)
    private String flightNumber;

    @Builder.Default
    @Column(name = "with_chauffeur", nullable = false)
    private boolean withChauffeur = true;

    @Builder.Default
    @Column(name = "status", nullable = false, length = 30)
    private String status = "PENDING"; // PENDING, CONFIRMED, COMPLETED, CANCELLED

    @Lob
    @Column(name = "special_requests", columnDefinition = "TEXT")
    private String specialRequests;

    @Lob
    @Column(name = "admin_notes", columnDefinition = "TEXT")
    private String adminNotes;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
}
