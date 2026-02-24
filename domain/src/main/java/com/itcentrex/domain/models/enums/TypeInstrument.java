package com.itcentrex.domain.models.enums;

import java.util.List;

public enum TypeInstrument {
    COMPTE_BANCAIRE, CARTE_BANCAIRE, MOBILE_WALLET, COMPTE_FIDELITE, SOUS_COMPTE;

    public static List<TypeInstrument> typeInstrumentPaiements() {
        return List.of(TypeInstrument.values());
    }

}