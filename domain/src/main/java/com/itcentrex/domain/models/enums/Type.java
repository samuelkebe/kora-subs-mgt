package com.itcentrex.domain.models.enums;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public enum Type {
    VINGT_CINQ_FEUILLETS,
    CINQUANTE_FEUILLETS;

    public static List<Type> types() {
        return Arrays.stream(Type.values()).collect(Collectors.toList());
    }
}
