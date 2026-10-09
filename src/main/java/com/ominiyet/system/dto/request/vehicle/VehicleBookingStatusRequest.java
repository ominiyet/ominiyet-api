package com.ominiyet.system.dto.request.vehicle;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class VehicleBookingStatusRequest {

    @NotBlank(message = "Status is required")
    private String status; // PENDING, CONFIRMED, COMPLETED, CANCELLED

    private String adminNotes;
}
