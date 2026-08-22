package com.itcentrex.domain.models;

import com.itcentrex.domain.models.enums.StatutCollaborateur;
import com.itcentrex.domain.models.enums.TypeCollaborateur;
import java.time.LocalDateTime;

public class Collaborateur {
    private Integer id;
    private String refCollaborateur;
    private LocalDateTime dateCreation;
    private String nom;
    private String prenom;
    private String telephone;
    private String emailProfessionnelle;
    private StatutCollaborateur statutCollaborateur;
    private TypeCollaborateur typeCollaborateur;
    private Utilisateur utilisateurCollaborateur;

    public Collaborateur() {
    }

    public Collaborateur(Integer id, String refCollaborateur, LocalDateTime dateCreation, String nom, String prenom, String telephone, String emailProfessionnelle, StatutCollaborateur statutCollaborateur, TypeCollaborateur typeCollaborateur, Utilisateur utilisateurCollaborateur) {
        this.id = id;
        this.refCollaborateur = refCollaborateur;
        this.dateCreation = dateCreation;
        this.nom = nom;
        this.prenom = prenom;
        this.telephone = telephone;
        this.emailProfessionnelle = emailProfessionnelle;
        this.statutCollaborateur = statutCollaborateur;
        this.typeCollaborateur = typeCollaborateur;
        this.utilisateurCollaborateur = utilisateurCollaborateur;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getRefCollaborateur() {
        return refCollaborateur;
    }

    public void setRefCollaborateur(String refCollaborateur) {
        this.refCollaborateur = refCollaborateur;
    }

    public LocalDateTime getDateCreation() {
        return dateCreation;
    }

    public void setDateCreation(LocalDateTime dateCreation) {
        this.dateCreation = dateCreation;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public String getTelephone() {
        return telephone;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    public String getEmailProfessionnelle() {
        return emailProfessionnelle;
    }

    public void setEmailProfessionnelle(String emailProfessionnelle) {
        this.emailProfessionnelle = emailProfessionnelle;
    }

    public StatutCollaborateur getStatutCollaborateur() {
        return statutCollaborateur;
    }

    public void setStatutCollaborateur(StatutCollaborateur statutCollaborateur) {
        this.statutCollaborateur = statutCollaborateur;
    }

    public TypeCollaborateur getTypeCollaborateur() {
        return typeCollaborateur;
    }

    public void setTypeCollaborateur(TypeCollaborateur typeCollaborateur) {
        this.typeCollaborateur = typeCollaborateur;
    }

    public Utilisateur getUtilisateurCollaborateur() {
        return utilisateurCollaborateur;
    }

    public void setUtilisateurCollaborateur(Utilisateur utilisateurCollaborateur) {
        this.utilisateurCollaborateur = utilisateurCollaborateur;
    }

    private Collaborateur(Builder builder) {
        id = builder.id;
        refCollaborateur = builder.refCollaborateur;
        dateCreation = builder.dateCreation;
        nom = builder.nom;
        prenom = builder.prenom;
        telephone = builder.telephone;
        emailProfessionnelle = builder.emailProfessionnelle;
        statutCollaborateur = builder.statutCollaborateur;
        typeCollaborateur = builder.typeCollaborateur;
        utilisateurCollaborateur = builder.utilisateurCollaborateur;
    }


    public static final class Builder {
        private Integer id;
        private String refCollaborateur;
        private LocalDateTime dateCreation;
        private String nom;
        private String prenom;
        private String telephone;
        private String emailProfessionnelle;
        private StatutCollaborateur statutCollaborateur;
        private TypeCollaborateur typeCollaborateur;
        private Utilisateur utilisateurCollaborateur;

        public Builder() {
        }

        public Builder id(Integer val) {
            id = val;
            return this;
        }

        public Builder refCollaborateur(String val) {
            refCollaborateur = val;
            return this;
        }

        public Builder dateCreation(LocalDateTime val) {
            dateCreation = val;
            return this;
        }

        public Builder nom(String val) {
            nom = val;
            return this;
        }

        public Builder prenom(String val) {
            prenom = val;
            return this;
        }

        public Builder telephone(String val) {
            telephone = val;
            return this;
        }

        public Builder emailProfessionnelle(String val) {
            emailProfessionnelle = val;
            return this;
        }

        public Builder statutCollaborateur(StatutCollaborateur val) {
            statutCollaborateur = val;
            return this;
        }

        public Builder typeCollaborateur(TypeCollaborateur val) {
            typeCollaborateur = val;
            return this;
        }

        public Builder utilisateurCollaborateur(Utilisateur val) {
            utilisateurCollaborateur = val;
            return this;
        }

        public Collaborateur build() {
            return new Collaborateur(this);
        }
    }
}


