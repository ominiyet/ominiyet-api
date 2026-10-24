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
public class GalleryImageRequest {

    @NotBlank(message = "Image URL is required.")
    private String imageUrl;

    private String title;

    private String category;

    private Integer displayOrder;

    private Boolean isActive;
}
