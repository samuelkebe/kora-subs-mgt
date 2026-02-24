package com.itcentrex.domain.models.enums;

import java.util.Arrays;
import java.util.List;

public enum Civilite {
    MONSIEUR,
    MADAME,
    MADEMOISELLE;

    public static List<Civilite> civilites() {
        return Arrays.asList(Civilite.values());
    }
}
