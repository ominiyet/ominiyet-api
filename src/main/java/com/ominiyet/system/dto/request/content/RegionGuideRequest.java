package com.ominiyet.system.dto.request.content;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RegionGuideRequest {

    private String slug;

    @NotBlank(message = "Region name is required")
    @Size(max = 255, message = "Name cannot exceed 255 characters")
    private String name;

    @NotBlank(message = "Province is required")
    @Size(max = 100, message = "Province cannot exceed 100 characters")
    private String province;

    @NotBlank(message = "Subtitle is required")
    @Size(max = 500, message = "Subtitle cannot exceed 500 characters")
    private String subtitle;

    @NotBlank(message = "Recommended days is required")
    @Size(max = 50, message = "Days cannot exceed 50 characters")
    private String days;

    @NotBlank(message = "Icon name is required")
    @Size(max = 50, message = "Icon cannot exceed 50 characters")
    private String icon;

    private String associatedDistrictIds;

    private Double pinX;
    private Double pinY;
    private String pinLabel;

    private String overview;

    private String tags;

    private String destinationsJson;

    private List<DestinationItemDto> destinations;

    @Size(max = 1024, message = "YouTube video URL cannot exceed 1024 characters")
    private String youtubeVideoUrl;

    private Integer displayOrder;

    private Boolean isActive;
}
