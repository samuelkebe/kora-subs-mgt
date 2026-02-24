package com.itcentrex.domain.models.enums;

import java.util.Arrays;
import java.util.List;

public enum StatutClient {
    ACTIF, INACTIF, BLOQUE;

    public static List<StatutClient> statutClients() {
        return Arrays.asList(StatutClient.values());
    }
}
