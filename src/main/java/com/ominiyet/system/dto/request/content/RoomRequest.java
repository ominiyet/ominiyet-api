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
public class RoomRequest {

    private String slug;

    @NotBlank(message = "Room title is required")
    private String title;

    private String subTitle;

    private String roomType;

    private String price;

    private String period;

    private String guests;

    private Integer maxAdults;

    private Integer maxChildren;

    private String size;

    private String bedConfiguration;

    @NotBlank(message = "Primary cover image is required")
    private String primaryImage;

    private String galleryImages;

    private String videoUrl;

    private String features;

    private String notAllowedThings;

    private String overview;

    @Builder.Default
    private Integer displayOrder = 1;

    @Builder.Default
    private Boolean isActive = true;
}
