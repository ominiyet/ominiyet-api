package com.ominiyet.system.dto.request.vehicle;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AirportTransferRequest {

    @NotBlank(message = "Destination is required")
    @Size(max = 150, message = "Destination must not exceed 150 characters")
    private String destination;

    @NotBlank(message = "Approximate driving time is required")
    @Size(max = 80, message = "Approx time must not exceed 80 characters")
    private String approxTime;

    @NotNull(message = "Sedan rate is required")
    @Positive(message = "Sedan rate must be greater than zero")
    private Double sedanRate;

    @NotNull(message = "Van rate is required")
    @Positive(message = "Van rate must be greater than zero")
    private Double vanRate;

    private Integer displayOrder;

    private Boolean isActive;
}
