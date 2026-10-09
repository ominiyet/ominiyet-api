package com.ominiyet.system.dto.request.content;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DestinationItemDto {
    private String name;
    private String category;
    private String image;
    private String hours;
    private String fee;
    private String duration;
    private String bestTime;
    private String dressCode;
    private String description;
    private List<String> highlights;
    private Double lat;
    private Double lng;
}
