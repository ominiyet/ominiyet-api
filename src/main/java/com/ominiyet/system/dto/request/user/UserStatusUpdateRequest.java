package com.ominiyet.system.dto.request.user;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserStatusUpdateRequest {

    /**
     * Action to perform: "ACTIVE", "INACTIVE", "LOCKED", "UNLOCKED"
     */
    @NotBlank(message = "Status action is required")
    private String status;

    /**
     * Optional lock duration in minutes (used when status is "LOCKED"). Default is 60 minutes.
     */
    private Integer lockDurationMinutes;
}
