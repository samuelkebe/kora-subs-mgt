package com.itcentrex.domain.requests;

import com.itcentrex.domain.models.enums.StatutCollaborateur;
import com.itcentrex.domain.models.enums.TypeCollaborateur;

import java.time.LocalDateTime;

public class CollaborateurRequest {

    private Integer id;
    private String nom;
    private String prenom;
    private String telephone;
    private String emailProfessionnelle;
    private String refCollaborateur;
    private StatutCollaborateur statutCollaborateur;
    private TypeCollaborateur typeCollaborateur;

    public CollaborateurRequest() {
    }

    public CollaborateurRequest(Integer id, String nom, String prenom, String telephone, String emailProfessionnelle, String refCollaborateur, StatutCollaborateur statutCollaborateur, TypeCollaborateur typeCollaborateur) {
        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
        this.telephone = telephone;
        this.emailProfessionnelle = emailProfessionnelle;
        this.refCollaborateur = refCollaborateur;
        this.statutCollaborateur = statutCollaborateur;
        this.typeCollaborateur = typeCollaborateur;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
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

    public String getRefCollaborateur() {
        return refCollaborateur;
    }

    public void setRefCollaborateur(String refCollaborateur) {
        this.refCollaborateur = refCollaborateur;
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

    private CollaborateurRequest(Builder builder) {
        id = builder.id;
        nom = builder.nom;
        prenom = builder.prenom;
        telephone = builder.telephone;
        emailProfessionnelle = builder.emailProfessionnelle;
        refCollaborateur = builder.refCollaborateur;
        statutCollaborateur = builder.statutCollaborateur;
        typeCollaborateur = builder.typeCollaborateur;
    }


    @Override
    public String toString() {
        return "CollaborateurRequest{" +
                "id=" + id +
                ", nom='" + nom + '\'' +
                ", prenom='" + prenom + '\'' +
                ", telephone='" + telephone + '\'' +
                ", emailProfessionnelle='" + emailProfessionnelle + '\'' +
                ", refCollaborateur='" + refCollaborateur + '\'' +
                ", statutCollaborateur=" + statutCollaborateur +
                ", typeCollaborateur=" + typeCollaborateur +
                '}';
    }

    public static final class Builder {
        private Integer id;
        private String nom;
        private String prenom;
        private String telephone;
        private String emailProfessionnelle;
        private String refCollaborateur;
        private StatutCollaborateur statutCollaborateur;
        private TypeCollaborateur typeCollaborateur;

        public Builder() {
        }

        public Builder id(Integer val) {
            id = val;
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

        public Builder refCollaborateur(String val) {
            refCollaborateur = val;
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

        public CollaborateurRequest build() {
            return new CollaborateurRequest(this);
        }
    }
}
