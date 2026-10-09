package com.ominiyet.system.dto.response.vehicle;

import lombok.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class VehicleBookingResponse {

    private UUID id;
    private String bookingRef;
    private String fullName;
    private String email;
    private String phone;
    private String country;
    private String serviceType;
    private String vehicleName;
    private String vehicleSlug;
    private String pickupLocation;
    private String dropoffLocation;
    private String pickupDate;
    private String returnDate;
    private Integer rentalDays;
    private Double ratePerDay;
    private Double estimatedTotal;
    private Integer passengersCount;
    private String flightNumber;
    private boolean withChauffeur;
    private String status;
    private String specialRequests;
    private String adminNotes;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
