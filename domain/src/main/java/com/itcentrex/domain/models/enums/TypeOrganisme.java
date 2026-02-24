package com.itcentrex.domain.models.enums;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public enum TypeOrganisme {
    BOURSE,
    TRESOR_PUBLIC;

    public static List<TypeOrganisme> typesOrganisme() {
        return Arrays.stream(TypeOrganisme.values()).collect(Collectors.toList());
    }
}
