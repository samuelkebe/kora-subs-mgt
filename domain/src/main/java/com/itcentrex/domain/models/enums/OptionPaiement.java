package com.itcentrex.domain.models.enums;

import java.util.List;

public enum OptionPaiement {
    PAIEMENT_PRECOMPTE,
    PEAIEMENT_ECHEANCE;

    public static List<OptionPaiement> getAll() {
        return List.of(values());

    }
}
