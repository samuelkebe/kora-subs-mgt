package com.itcentrex.domain.utils;

import java.security.SecureRandom;

public class SecureOtpGenerator {
    private static final SecureRandom secureRandom = new SecureRandom();

    public static String generateOtp(int length) {
        if (length <= 0) length =6;
        StringBuilder otp = new StringBuilder();
        for (int i = 0; i < length; i++) {
            otp.append(secureRandom.nextInt(10));
        }
        return otp.toString();
    }

}
