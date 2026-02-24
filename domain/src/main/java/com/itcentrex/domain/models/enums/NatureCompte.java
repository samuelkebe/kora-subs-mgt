package com.itcentrex.domain.models.enums;

import java.util.Arrays;
import java.util.List;

public enum NatureCompte {
    INDIVIDUELLE, JOINT;

    public static List<NatureCompte> getAll(){
        return Arrays.asList(NatureCompte.values());
    }
}
