package com.ominiyet.system.controller.core;

import com.ominiyet.system.dto.request.core.VisitorTrackRequest;
import com.ominiyet.system.dto.response.core.VisitorResponse;
import com.ominiyet.system.service.core.VisitorService;
import com.ominiyet.system.util.ApiResponse;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/public/visitors")
@RequiredArgsConstructor
@Slf4j
public class PublicVisitorController {

    private final VisitorService visitorService;

    @PostMapping("/track")
    public ResponseEntity<ApiResponse<VisitorResponse>> trackVisitor(
            @RequestBody(required = false) VisitorTrackRequest request,
            HttpServletRequest httpRequest) {
        if (request == null) {
            request = new VisitorTrackRequest();
        }
        VisitorResponse response = visitorService.recordVisit(request, httpRequest);
        return ResponseEntity.ok(ApiResponse.ok("Visitor recorded successfully.", response));
    }
}
