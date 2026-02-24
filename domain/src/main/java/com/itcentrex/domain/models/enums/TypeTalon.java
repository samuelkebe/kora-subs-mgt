package com.itcentrex.domain.models.enums;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public enum TypeTalon {
    AVEC, SANS;

    public static List<TypeTalon> typesTalon() {
        return Arrays.stream(TypeTalon.values()).collect(Collectors.toList());
    }
}
