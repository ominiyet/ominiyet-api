package com.ominiyet.system.controller.content;

import com.ominiyet.system.dto.response.content.HeroSlideResponse;
import com.ominiyet.system.service.content.HeroSlideService;
import com.ominiyet.system.util.ApiResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/public/hero-slides")
@RequiredArgsConstructor
@Slf4j
public class PublicHeroSlideController {

    private final HeroSlideService heroSlideService;

    /**
     * Public endpoint to fetch active hero slides for the guest-facing website.
     */
    @GetMapping
    public ResponseEntity<ApiResponse<List<HeroSlideResponse>>> getActiveHeroSlides() {
        List<HeroSlideResponse> slides = heroSlideService.getActiveSlides();
        return ResponseEntity.ok(ApiResponse.ok("Hero slides fetched successfully.", slides));
    }
}
