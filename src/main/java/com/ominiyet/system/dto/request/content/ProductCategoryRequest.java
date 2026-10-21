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
public class ProductCategoryRequest {

    private String slug;

    @NotBlank(message = "Category name is required")
    private String name;

    private String description;

    private String icon;

    private Integer displayOrder;

    @Builder.Default
    private Boolean isActive = true;
}
