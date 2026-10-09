package com.ominiyet.system.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record PhoneLoginRequest(

        @NotBlank(message = "Phone number is required")
        @Size(max = 20)
        String phone,

        @NotBlank(message = "Dial code is required")
        @Size(max = 10)
        String dialCode,

        @NotBlank(message = "ISO country code is required")
        @Size(min = 2, max = 2)
        String isoCode
) {}
