package com.ominiyet.system.dto.response.content;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.ominiyet.system.dto.request.content.DestinationItemDto;
import com.ominiyet.system.entity.content.RegionGuide;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import java.time.LocalDateTime;
import java.util.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Slf4j
public class RegionGuideResponse {

    private static final ObjectMapper OBJECT_MAPPER = new ObjectMapper();

    private UUID id;
    private String slug;
    private String name;
    private String province;
    private String subtitle;
    private String days;
    private String icon;
    private String associatedDistrictIds;
    private List<String> associatedDistrictList;
    private Double pinX;
    private Double pinY;
    private String pinLabel;
    private String overview;
    private String tags;
    private List<String> tagsList;
    private String destinationsJson;
    private List<DestinationItemDto> destinations;
    private String youtubeVideoUrl;
    private Integer displayOrder;
    private boolean isActive;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public static RegionGuideResponse fromEntity(RegionGuide entity) {
        if (entity == null) return null;

        List<DestinationItemDto> destinationList = new ArrayList<>();
        if (entity.getDestinationsJson() != null && !entity.getDestinationsJson().isBlank()) {
            try {
                destinationList = OBJECT_MAPPER.readValue(
                        entity.getDestinationsJson(),
                        new TypeReference<List<DestinationItemDto>>() {}
                );
            } catch (Exception e) {
                log.warn("Failed to parse destinations JSON for region {}: {}", entity.getSlug(), e.getMessage());
            }
        }

        List<String> districtList = new ArrayList<>();
        if (entity.getAssociatedDistrictIds() != null && !entity.getAssociatedDistrictIds().isBlank()) {
            districtList = Arrays.stream(entity.getAssociatedDistrictIds().split(","))
                    .map(String::trim)
                    .filter(s -> !s.isEmpty())
                    .toList();
        }

        List<String> tagList = new ArrayList<>();
        if (entity.getTags() != null && !entity.getTags().isBlank()) {
            tagList = Arrays.stream(entity.getTags().split(","))
                    .map(String::trim)
                    .filter(s -> !s.isEmpty())
                    .toList();
        }

        return RegionGuideResponse.builder()
                .id(entity.getId())
                .slug(entity.getSlug())
                .name(entity.getName())
                .province(entity.getProvince())
                .subtitle(entity.getSubtitle())
                .days(entity.getDays())
                .icon(entity.getIcon())
                .associatedDistrictIds(entity.getAssociatedDistrictIds())
                .associatedDistrictList(districtList)
                .pinX(entity.getPinX())
                .pinY(entity.getPinY())
                .pinLabel(entity.getPinLabel())
                .overview(entity.getOverview())
                .tags(entity.getTags())
                .tagsList(tagList)
                .destinationsJson(entity.getDestinationsJson())
                .destinations(destinationList)
                .youtubeVideoUrl(entity.getYoutubeVideoUrl())
                .displayOrder(entity.getDisplayOrder())
                .isActive(entity.isActive())
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                .build();
    }
}
