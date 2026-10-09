package com.ominiyet.system.util;

import java.security.SecureRandom;

public final class OtpUtil {

    private static final SecureRandom RANDOM = new SecureRandom();

    private OtpUtil() {}

    public static String generate() {
        int otp = RANDOM.nextInt(900_000) + 100_000; // 100000–999999
        return String.valueOf(otp);
    }
}
