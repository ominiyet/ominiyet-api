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
public class MonthSeasonRequest {

    @NotBlank(message = "Month code is required (e.g. JAN, FEB)")
    @Size(max = 10, message = "Month code cannot exceed 10 characters")
    private String monthCode;

    @NotBlank(message = "Month name is required (e.g. January)")
    @Size(max = 50, message = "Month name cannot exceed 50 characters")
    private String monthName;

    @NotBlank(message = "Icon type is required (e.g. sun, cloud-sun, cloud-rain, cloud-sun-rain)")
    @Size(max = 50, message = "Icon type cannot exceed 50 characters")
    private String iconType;

    @NotBlank(message = "Temperature is required (e.g. 28°C)")
    @Size(max = 20, message = "Temperature cannot exceed 20 characters")
    private String temp;

    @NotBlank(message = "Rain label is required (e.g. Low rain, Wet season)")
    @Size(max = 50, message = "Rain label cannot exceed 50 characters")
    private String rain;

    @NotBlank(message = "Status is required (best, good, average)")
    @Size(max = 20, message = "Status cannot exceed 20 characters")
    private String status;

    @Size(max = 20, message = "Badge cannot exceed 20 characters")
    private String badge;

    private String climateGuide;

    private Integer displayOrder;

    private Boolean isActive;
}
