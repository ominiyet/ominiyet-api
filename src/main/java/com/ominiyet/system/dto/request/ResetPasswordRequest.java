package com.ominiyet.system.dto.request;

import com.ominiyet.system.util.ValidPassword;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record ResetPasswordRequest(

        @NotBlank(message = "Email is required")
        @Email(message = "Invalid email format")
        @Size(max = 255)
        String email,

        @NotBlank(message = "Reset code is required")
        @Pattern(regexp = "^[0-9]{6}$", message = "Reset code must be a 6-digit number")
        String code,

        @NotBlank(message = "New password is required")
        @ValidPassword
        String password
) {}
