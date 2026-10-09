package com.ominiyet.system.dto.request.content;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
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

    @NotBlank(message = "Title is required")
    @Size(max = 255, message = "Title cannot exceed 255 characters")
    private String title;

    @NotBlank(message = "Category is required (cultural, beach, wildlife, honeymoon, adventure)")
    @Size(max = 50, message = "Category cannot exceed 50 characters")
    private String category;

    @Size(max = 50, message = "Badge text cannot exceed 50 characters")
    private String badgeText;

    @Size(max = 20, message = "Badge color cannot exceed 20 characters")
    private String badgeColor;

    @NotBlank(message = "Image URL is required")
    @Size(max = 2048, message = "Image URL cannot exceed 2048 characters")
    private String imageUrl;

    private String galleryImages;

    @NotBlank(message = "Meta tag is required (e.g. 📅 7D / 6N · 👥 2–12 Pax · 🚗 Private)")
    @Size(max = 100, message = "Meta cannot exceed 100 characters")
    private String meta;

    @NotBlank(message = "Inclusions are required")
    @Size(max = 500, message = "Inclusions cannot exceed 500 characters")
    private String inclusions;

    private String description;

    @NotBlank(message = "Price is required (e.g. $680)")
    @Size(max = 50, message = "Price cannot exceed 50 characters")
    private String price;

    @NotBlank(message = "Price per is required (e.g. / person)")
    @Size(max = 50, message = "Price per cannot exceed 50 characters")
    private String pricePer;

    @Size(max = 1024, message = "YouTube video URL cannot exceed 1024 characters")
    private String youtubeVideoUrl;

    private String itineraryDetails;

    private Integer displayOrder;

    private Boolean isActive;
}
