package com.ominiyet.system.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record PhoneSignupRequest(

        @NotBlank(message = "First name is required")
        @Size(max = 100)
        String firstName,

        @NotBlank(message = "Last name is required")
        @Size(max = 100)
        String lastName,

        @NotBlank(message = "Phone number is required")
        @Size(max = 20)
        String phone,

        @NotBlank(message = "Dial code is required")
        @Size(max = 10)
        String dialCode,

        @NotBlank(message = "ISO country code is required")
        @Size(min = 2, max = 2)
        String isoCode,

        @Size(max = 12)
        String referralCode
) {}
