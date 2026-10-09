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
public class UnmissableSpotRequest {

    @NotBlank(message = "Spot number is required (e.g. 01, 02)")
    @Size(max = 10, message = "Spot number cannot exceed 10 characters")
    private String spotNumber;

    @NotBlank(message = "Tag is required (e.g. Best Train Journey on Earth)")
    @Size(max = 100, message = "Tag cannot exceed 100 characters")
    private String tag;

    @NotBlank(message = "Title is required")
    @Size(max = 255, message = "Title cannot exceed 255 characters")
    private String title;

    private String sub;

    @NotBlank(message = "Image URL is required")
    @Size(max = 2048, message = "Image URL cannot exceed 2048 characters")
    private String imageUrl;

    @Size(max = 50, message = "Badge text cannot exceed 50 characters")
    private String badgeText;

    @Size(max = 20, message = "Badge color cannot exceed 20 characters")
    private String badgeColor;

    @Size(max = 500, message = "Link cannot exceed 500 characters")
    private String link;

    @Size(max = 100, message = "Destination slug cannot exceed 100 characters")
    private String destinationSlug;

    @Size(max = 1024, message = "YouTube video URL cannot exceed 1024 characters")
    private String youtubeVideoUrl;

    private Integer displayOrder;

    private Boolean isActive;
}
