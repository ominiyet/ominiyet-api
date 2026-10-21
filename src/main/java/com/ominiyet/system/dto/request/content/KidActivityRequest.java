package com.ominiyet.system.dto.request.content;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class KidActivityRequest {

    @NotBlank(message = "Title is required")
    @Size(max = 255, message = "Title must not exceed 255 characters")
    private String title;

    @Size(max = 150, message = "Slug must not exceed 150 characters")
    private String slug;

    @Size(max = 500, message = "Subtitle must not exceed 500 characters")
    private String subTitle;

    @Size(max = 100, message = "Category must not exceed 100 characters")
    private String category;

    @Size(max = 100, message = "Age group must not exceed 100 characters")
    private String ageGroup;

    @Size(max = 100, message = "Duration must not exceed 100 characters")
    private String duration;

    @Size(max = 200, message = "Location must not exceed 200 characters")
    private String location;

    @Size(max = 50, message = "Price must not exceed 50 characters")
    private String price;

    @Size(max = 100, message = "Badge must not exceed 100 characters")
    private String badge;

    @NotBlank(message = "Primary image is required")
    @Size(max = 2048, message = "Primary image URL must not exceed 2048 characters")
    private String primaryImage;

    private String galleryImages;

    @Size(max = 2048, message = "Video URL must not exceed 2048 characters")
    private String videoUrl;

    private String features;

    private String notAllowedThings;

    private String overview;

    private Integer displayOrder;

    private Boolean active;
}
