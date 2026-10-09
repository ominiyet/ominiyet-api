package com.ominiyet.system.dto.response.vehicle;

import lombok.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AirportTransferResponse {

    private UUID id;
    private String destination;
    private String approxTime;
    private Double sedanRate;
    private Double vanRate;
    private Integer displayOrder;
    private boolean isActive;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
