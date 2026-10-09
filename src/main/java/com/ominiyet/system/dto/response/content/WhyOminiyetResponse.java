package com.ominiyet.system.dto.response.content;

import lombok.*;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class WhyOminiyetResponse {

    private WhyOminiyetSectionResponse section;
    private List<WhyOminiyetFeatureResponse> features;
}
