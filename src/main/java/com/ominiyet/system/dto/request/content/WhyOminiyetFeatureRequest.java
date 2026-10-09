package com.ominiyet.system.dto.request.content;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class WhyOminiyetFeatureRequest {

    @NotBlank(message = "Title is required")
    @Size(max = 255, message = "Title must not exceed 255 characters")
    private String title;

    @NotBlank(message = "Description is required")
    @Size(max = 1000, message = "Description must not exceed 1000 characters")
    private String description;

    @NotBlank(message = "Icon is required")
    @Size(max = 50, message = "Icon must not exceed 50 characters")
    private String icon;

    @Size(max = 50, message = "Icon background class must not exceed 50 characters")
    private String iconBg;

    @Size(max = 50, message = "Icon color class must not exceed 50 characters")
    private String iconColor;

    private Integer displayOrder;

    private Boolean isActive;
}
