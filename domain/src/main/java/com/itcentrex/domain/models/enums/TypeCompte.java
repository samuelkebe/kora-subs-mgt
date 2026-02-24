package com.itcentrex.domain.models.enums;

import java.util.Arrays;
import java.util.List;

public enum TypeCompte {
    EPARGNE, CHEQUE, DAT, TITRE, INTERNE;

    public static List<TypeCompte> typeComptes(){
        return Arrays.asList(TypeCompte.values());
    }
}
