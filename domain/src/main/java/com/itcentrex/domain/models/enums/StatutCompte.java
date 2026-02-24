package com.itcentrex.domain.models.enums;

import java.util.Arrays;
import java.util.List;

public enum StatutCompte {
    ACTIF, INACTIF, BLOQUE;

    public static List<StatutCompte> statutComptes() {
        return Arrays.asList(StatutCompte.values());
    }
}
