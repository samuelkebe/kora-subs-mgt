package com.itcentrex.domain.models.enums;

import java.util.List;

public enum StatutCollaborateur {
    ACTIF,
    INACTIF;

    public static List<StatutCollaborateur> StatutCollaborateurs() {
        return List.of(StatutCollaborateur.values());
    }
}
