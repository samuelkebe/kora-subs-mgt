package com.itcentrex.domain.models.Security;


public interface Principal {

    Integer getId();

    String getCodeExploitant();

    String getEmail();

    String getLogin();

    String getNom();

    String getPrenom();


    Boolean getStatutActif();

    String getPageAccueil();

    default String userInfos() {
        return String.format("%s %s (%s)", getNom(), getPrenom(), getEmail());
    }

    default String fullName() {
        return String.format("%s %s", getNom(), getPrenom());
    }

}
