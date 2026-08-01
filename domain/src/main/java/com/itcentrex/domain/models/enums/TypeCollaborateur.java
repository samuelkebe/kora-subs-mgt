package com.itcentrex.domain.models.enums;

import java.util.List;

public enum TypeCollaborateur {
    EMPLOYE,
    STAGIAIRE,
    RH;

    public static List<TypeCollaborateur> typeCollaborateurs() {
        return List.of(TypeCollaborateur.values());
    }
}
