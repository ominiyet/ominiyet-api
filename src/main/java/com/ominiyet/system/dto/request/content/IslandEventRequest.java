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
public class IslandEventRequest {

    private String slug;

    @NotBlank(message = "Title is required")
    @Size(max = 255, message = "Title cannot exceed 255 characters")
    private String title;

    @NotBlank(message = "Date text is required (e.g. July — August 2026)")
    @Size(max = 100, message = "Date text cannot exceed 100 characters")
    private String dateText;

    private java.time.LocalDate eventDate;

    private java.time.LocalDate endDate;

    @Size(max = 50, message = "Category cannot exceed 50 characters")
    private String category;

    @Size(max = 50, message = "Badge text cannot exceed 50 characters")
    private String badgeText;

    @NotBlank(message = "Icon is required (e.g. 🕯️, 🌕, 🌊)")
    @Size(max = 50, message = "Icon cannot exceed 50 characters")
    private String icon;

    @NotBlank(message = "Description is required")
    @Size(max = 1000, message = "Description cannot exceed 1000 characters")
    private String description;

    @NotBlank(message = "Location is required")
    @Size(max = 255, message = "Location cannot exceed 255 characters")
    private String location;

    @Size(max = 2048, message = "Image URL cannot exceed 2048 characters")
    private String imageUrl;

    @Size(max = 1024, message = "YouTube video URL cannot exceed 1024 characters")
    private String youtubeVideoUrl;

    private String details;

    private Integer displayOrder;

    @com.fasterxml.jackson.annotation.JsonAlias({"active", "isActive"})
    private Boolean isActive;
}
