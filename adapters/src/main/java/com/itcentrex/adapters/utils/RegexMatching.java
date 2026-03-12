package com.itcentrex.adapters.utils;

public class RegexMatching {


    private static final String URL_REGEX = "^(https?://)?([\\w\\-]+\\.)+[\\w\\-]+(:\\d+)?(/\\S*)?$";

    public static boolean isValidUrl(String url) {
        return url.matches(URL_REGEX);
    }
}
