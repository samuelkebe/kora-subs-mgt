package com.itcentrex.domain.models.enums;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public enum TypeDeCarte {
    PREPAYEE, DEBIT, CREDIT;

    public static List<TypeDeCarte> typesDeCarte() {
        return Arrays.stream(TypeDeCarte.values()).collect(Collectors.toList());
    }
}
