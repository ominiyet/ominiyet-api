package com.ominiyet.system.dto.request.user;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PhoneInviteVerifyRequest {

    @NotBlank(message = "Phone number is required")
    private String phone;

    @Builder.Default
    private String dialCode = "94";

    @Builder.Default
    private String isoCode = "LK";

    @NotBlank(message = "Verification code is required")
    @Pattern(regexp = "^\\d{6}$", message = "OTP must be a 6-digit number")
    private String otp;

    @Builder.Default
    private String role = "USER";
}
