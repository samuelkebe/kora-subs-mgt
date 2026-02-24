package com.itcentrex.domain.models.enums;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public enum Option {
    BARRE, NON_BARRE;

    public static List<Option> options() {
        return Arrays.stream(Option.values()).collect(Collectors.toList());
    }
}
