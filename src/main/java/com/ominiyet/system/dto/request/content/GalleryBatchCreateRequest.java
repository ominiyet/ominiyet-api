package com.ominiyet.system.dto.request.content;

import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GalleryBatchCreateRequest {

    @NotEmpty(message = "At least one image URL is required.")
    private List<String> imageUrls;

    private String category;

    private String title;
}
