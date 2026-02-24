package com.itcentrex.domain.models.enums;

import java.util.List;

public enum StatutPaiementInteretAnticipe {
    ANTICIPE("Anticipe"),
    NON_ANTICIPE("Non anticipe");

    private final String label;

    StatutPaiementInteretAnticipe(String label) {
        this.label = label;
    }

    public static List<StatutPaiementInteretAnticipe> getAll() {
        return List.of(values());
    }

    public String getLabel() {
        return label;
    }

    @Override
    public String toString() {
        return name();
    }

}
