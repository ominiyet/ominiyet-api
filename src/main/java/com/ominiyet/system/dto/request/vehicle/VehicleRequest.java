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
public class VehicleRequest {

    @NotBlank(message = "Vehicle name is required")
    @Size(max = 150, message = "Name must not exceed 150 characters")
    private String name;

    @Size(max = 100, message = "Slug must not exceed 100 characters")
    private String slug;

    @NotBlank(message = "Category is required")
    @Size(max = 100, message = "Category must not exceed 100 characters")
    private String category;

    @Size(max = 150, message = "Model must not exceed 150 characters")
    private String model;

    @NotBlank(message = "Image URL is required")
    @Size(max = 2048, message = "Image URL must not exceed 2048 characters")
    private String imageUrl;

    @NotBlank(message = "Passengers count/capacity is required")
    @Size(max = 50, message = "Passengers text must not exceed 50 characters")
    private String passengers;

    @Size(max = 50, message = "Luggage text must not exceed 50 characters")
    private String luggage;

    @NotNull(message = "Rate per day is required")
    @Positive(message = "Rate per day must be greater than zero")
    private Double ratePerDay;

    @Size(max = 80, message = "Badge text must not exceed 80 characters")
    private String badge;

    private String description;

    @Size(max = 500, message = "Specs must not exceed 500 characters")
    private String specs; // Comma-separated: "1–3 Pax, A/C, WiFi, Insured"

    private String features; // Comma-separated or newline-separated features

    private String notAllowedThings; // Comma-separated or newline-separated rules/restrictions

    private String galleryImages; // Comma or newline-separated image URLs

    @Size(max = 2048, message = "Video URL must not exceed 2048 characters")
    private String videoUrl;

    @Size(max = 255, message = "Recommended for text must not exceed 255 characters")
    private String recommendedFor;

    private Integer displayOrder;

    private Boolean isActive;
}
