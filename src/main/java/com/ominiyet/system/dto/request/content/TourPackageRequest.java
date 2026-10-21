package com.ominiyet.system.dto.request.content;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TourPackageRequest {

    private String slug;

    @NotBlank(message = "Package title is required")
    private String title;

    @NotBlank(message = "Category is required (e.g. cultural, beach, wildlife, honeymoon, adventure)")
    private String category;

    private String categoryLabel;

    private String badgeText;

    private String badgeColor;

    @NotBlank(message = "Duration/Days is required (e.g. 7 Days / 6 Nights)")
    private String days;

    private String pax;

    private String vehicleType;

    private String price;

    private String pricePer;

    @NotBlank(message = "Cover image URL is required")
    private String imageUrl;

    private String galleryImages;

    private String youtubeVideoUrl;

    private String route;

    private String overview;

    private String inclusions;

    private String itinerary;

    private String hotels;

    // --- Geolocation ---
    private String locationName;

    private Double latitude;

    private Double longitude;

    @Builder.Default
    private Integer displayOrder = 1;

    @Builder.Default
    private Boolean isActive = true;
}
