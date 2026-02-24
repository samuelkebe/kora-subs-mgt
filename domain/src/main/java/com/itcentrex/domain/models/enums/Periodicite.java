package com.itcentrex.domain.models.enums;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public enum Periodicite {
    JOURNALIERE, HEBDOMADAIRE, MENSUELLE, TRIMESTRIELLE,SEMESTRIELLE;

    public static List<Periodicite> periodicites(){
        return Arrays.stream(Periodicite.values()).collect(Collectors.toList());
    }
}
