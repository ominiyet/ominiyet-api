package com.ominiyet.system.dto.response.content;

import lombok.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class KidActivityResponse {

    private UUID id;
    private String slug;
    private String title;
    private String subTitle;
    private String category;
    private String ageGroup;
    private String duration;
    private String location;
    private String price;
    private String badge;
    private String primaryImage;
    private String galleryImages;
    private List<String> galleryImageList;
    private String videoUrl;
    private String features;
    private List<String> featureList;
    private String notAllowedThings;
    private List<String> notAllowedList;
    private String overview;
    private Integer displayOrder;
    private boolean active;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
