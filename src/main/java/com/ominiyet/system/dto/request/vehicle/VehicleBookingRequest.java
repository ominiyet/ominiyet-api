package com.ominiyet.system.dto.request.vehicle;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class VehicleBookingRequest {

    @NotBlank(message = "Full name is required")
    @Size(max = 150, message = "Name must not exceed 150 characters")
    private String fullName;

    @NotBlank(message = "Email is required")
    @Email(message = "Valid email is required")
    @Size(max = 150, message = "Email must not exceed 150 characters")
    private String email;

    @NotBlank(message = "Phone number is required")
    @Size(max = 50, message = "Phone must not exceed 50 characters")
    private String phone;

    @Size(max = 80, message = "Country must not exceed 80 characters")
    private String country;

    private String serviceType; // "DAILY_RENTAL" or "AIRPORT_TRANSFER"

    @NotBlank(message = "Vehicle or transfer name is required")
    private String vehicleName;

    private String vehicleSlug;

    @NotBlank(message = "Pickup location is required")
    private String pickupLocation;

    private String dropoffLocation;

    @NotBlank(message = "Pickup date is required")
    private String pickupDate;

    private String returnDate;

    private Integer rentalDays;

    private Double ratePerDay;

    private Double estimatedTotal;

    private Integer passengersCount;

    private String flightNumber;

    private Boolean withChauffeur;

    private String specialRequests;
}
