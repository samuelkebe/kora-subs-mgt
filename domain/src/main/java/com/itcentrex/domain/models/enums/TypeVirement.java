package com.itcentrex.domain.models.enums;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public enum TypeVirement {
    STANDARD, PERMANENT;

    public static List<TypeVirement> typesVirement() {
        return Arrays.stream(TypeVirement.values()).collect(Collectors.toList());
    }
}
