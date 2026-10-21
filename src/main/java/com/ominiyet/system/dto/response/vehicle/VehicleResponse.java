package com.ominiyet.system.dto.response.vehicle;

import lombok.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class VehicleResponse {

    private UUID id;
    private String slug;
    private String category;
    private String name;
    private String model;
    private String imageUrl;
    private String passengers;
    private String luggage;
    private Double ratePerDay;
    private String badge;
    private String description;
    private String specs;
    private List<String> specList;
    private String features;
    private List<String> featureList;
    private String notAllowedThings;
    private List<String> notAllowedList;
    private String galleryImages;
    private List<String> galleryImageList;
    private String videoUrl;
    private String recommendedFor;
    private Integer displayOrder;
    private boolean isActive;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
