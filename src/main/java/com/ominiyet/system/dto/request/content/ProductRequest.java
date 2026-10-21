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
public class ProductRequest {

    private String slug;

    @NotBlank(message = "Product name is required")
    private String name;

    @NotBlank(message = "Category slug is required")
    private String categorySlug;

    private String categoryName;

    private String tag;

    private String badge;

    private String origin;

    @NotBlank(message = "Product description is required")
    private String description;

    @NotBlank(message = "Image URL is required")
    private String imageUrl;

    private String galleryImages;

    private String inquiryMessage;

    private Integer displayOrder;

    @Builder.Default
    private Boolean isActive = true;
}
