package com.itcentrex.domain.models.enums;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public enum StatutVirement {
    ACTIF, INACTIF, EN_COURS, TERMINE, ANNULER, EN_ATTENTE, REFUSE, SUSPENDU, INITIE;

    public static List<StatutVirement> statuts() {
        return Arrays.stream(StatutVirement.values()).collect(Collectors.toList());
    }
}
