package com.ominiyet.system.controller.content;

import com.ominiyet.system.dto.response.content.WhySriLankaResponse;
import com.ominiyet.system.service.content.WhySriLankaService;
import com.ominiyet.system.util.ApiResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/public/why-sri-lanka")
@Slf4j
public class PublicWhySriLankaController {

    private final WhySriLankaService whySriLankaService;

    public PublicWhySriLankaController(WhySriLankaService whySriLankaService) {
        this.whySriLankaService = whySriLankaService;
    }

    /**
     * Public endpoint to fetch active Why Sri Lanka reasons for guest-facing website.
     */
    @GetMapping
    public ResponseEntity<ApiResponse<List<WhySriLankaResponse>>> getActiveReasons() {
        List<WhySriLankaResponse> reasons = whySriLankaService.getActiveReasons();
        return ResponseEntity.ok(ApiResponse.ok("Why Sri Lanka reasons fetched successfully.", reasons));
    }
}
