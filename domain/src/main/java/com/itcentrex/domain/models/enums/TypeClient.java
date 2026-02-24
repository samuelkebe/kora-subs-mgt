package com.itcentrex.domain.models.enums;

import java.util.Arrays;
import java.util.List;

public enum TypeClient {
    PERSONNE_PHYSIQUE,
    PERSONNE_MORALE;

    public static List<TypeClient> typeClients() {
        return Arrays.asList(TypeClient.values());
    }

    public String toString(){
        switch (this){
            case PERSONNE_MORALE:
                return "PERSONNE MORALE";
            case PERSONNE_PHYSIQUE:
                return "PERSONNE PHYSIQUE";
            default:

        }
        return "";
    }
}
