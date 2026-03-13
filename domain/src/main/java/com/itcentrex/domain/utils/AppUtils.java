package com.itcentrex.domain.utils;

import java.security.SecureRandom;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class AppUtils {
    private static final String EMAIL_REGEX = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$";

    public static String generateReference(String prefix) {
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyMMdd-HHmmss-SSS");
        String date = now.format(formatter);
        SecureRandom random = new SecureRandom();
        int randomNum = random.nextInt(999);
        return prefix + date + randomNum;
    }
    public static boolean isValidTelephone(String msidn) {
        // Ce regex vérifie que le MSISDN contient uniquement des chiffres, avec un '+' optionnel en début.
        String regex = "\\+?[0-9]+";

        // Vérifie que le format correspond et que la longueur est entre 8 et 15 caractères.
        return msidn.matches(regex) && msidn.length() > 8 && msidn.length() < 15;
    }
    public static boolean isValidEmail(String email) {
        if (email == null || email.isBlank()) {
            return false;
        }
        Pattern pattern = Pattern.compile(EMAIL_REGEX);
        Matcher matcher = pattern.matcher(email);
        return matcher.matches();
    }


}
