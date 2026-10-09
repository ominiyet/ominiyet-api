package com.ominiyet.system.util;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class PasswordConstraintValidator implements ConstraintValidator<ValidPassword, String> {

    private static final int MIN_LENGTH = 8;
    private static final int MAX_LENGTH = 128;

    @Override
    public boolean isValid(String password, ConstraintValidatorContext context) {
        if (password == null || password.isBlank()) {
            return true;
        }

        StringBuilder errors = new StringBuilder();

        if (password.length() < MIN_LENGTH || password.length() > MAX_LENGTH) {
            errors.append("Password must be 8–128 characters. ");
        }
        if (!password.matches(".*[A-Z].*")) {
            errors.append("Must contain at least one uppercase letter. ");
        }
        if (!password.matches(".*[a-z].*")) {
            errors.append("Must contain at least one lowercase letter. ");
        }
        if (!password.matches(".*\\d.*")) {
            errors.append("Must contain at least one digit. ");
        }
        if (!password.matches(".*[@#$%^&+=!*].*")) {
            errors.append("Must contain at least one special character (@#$%^&+=!*). ");
        }
        if (password.contains(" ")) {
            errors.append("Must not contain whitespace. ");
        }

        if (!errors.isEmpty()) {
            context.disableDefaultConstraintViolation();
            context.buildConstraintViolationWithTemplate(errors.toString().trim())
                    .addConstraintViolation();
            return false;
        }

        return true;
    }
}
