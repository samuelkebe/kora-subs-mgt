package com.itcentrex.domain.models.enums;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public enum TypeDeTitre {
//    ACTION, BON_DU_TRESOR, OBLIBATION;
    BON,
    OBLIGATION,
    EMPRUNT_OBLIGATAIRE,
    ACTION;

    public static List<TypeDeTitre> typesDeTitre() {
        return Arrays.stream(TypeDeTitre.values()).collect(Collectors.toList());
    }
}
