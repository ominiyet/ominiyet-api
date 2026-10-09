package com.ominiyet.system.controller.content;

import com.ominiyet.system.dto.response.content.WhyOminiyetResponse;
import com.ominiyet.system.service.content.WhyOminiyetService;
import com.ominiyet.system.util.ApiResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/public/why-ominiyet")
@RequiredArgsConstructor
@Slf4j
public class PublicWhyOminiyetController {

    private final WhyOminiyetService whyOminiyetService;

    /**
     * Public endpoint to fetch active Why Ominiyet section & feature cards for website.
     */
    @GetMapping
    public ResponseEntity<ApiResponse<WhyOminiyetResponse>> getPublicWhyOminiyet() {
        WhyOminiyetResponse response = whyOminiyetService.getPublicData();
        return ResponseEntity.ok(ApiResponse.ok("Why Ominiyet content fetched successfully.", response));
    }
}
