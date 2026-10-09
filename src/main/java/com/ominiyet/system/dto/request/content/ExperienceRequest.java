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
public class ExperienceRequest {

    private String slug;

    @NotBlank(message = "Icon is required (e.g. 🦁, 🚂, 🐋)")
    @Size(max = 50, message = "Icon cannot exceed 50 characters")
    private String icon;

    @NotBlank(message = "Title is required")
    @Size(max = 255, message = "Title cannot exceed 255 characters")
    private String title;

    @NotBlank(message = "Description is required")
    @Size(max = 1000, message = "Description cannot exceed 1000 characters")
    private String description;

    @Size(max = 100, message = "Badge cannot exceed 100 characters")
    private String badge;

    @NotBlank(message = "Image URL is required")
    @Size(max = 2048, message = "Image URL cannot exceed 2048 characters")
    private String imageUrl;

    private String galleryImages;

    @Size(max = 1024, message = "YouTube video URL cannot exceed 1024 characters")
    private String youtubeVideoUrl;

    private String details;

    @Size(max = 500, message = "Target link cannot exceed 500 characters")
    private String targetLink;

    private Integer displayOrder;

    private Boolean isActive;
}
