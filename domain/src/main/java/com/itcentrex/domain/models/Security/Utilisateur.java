/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.itcentrex.domain.models.Security;



import com.itcentrex.domain.models.enums.Role;

import java.io.Serializable;
import java.time.LocalDateTime;

public class Utilisateur implements Serializable {
    private static final long serialVersionUID = 6839172631570706350L;
    private Integer id;
    private LocalDateTime createdAt;
    private LocalDateTime deletedAt;
    private LocalDateTime dateDernConnexion;
    private LocalDateTime dateDernModification;
    private String email;
    private String login;
    private String codeExploitant;
    private String nom;
    private String prenom;
    private String password;
    private LocalDateTime datePasswordExpire;
    private Boolean statutActif;
    private Role role;
    private Integer idUsagerGimpay;
    private String refUsagerGIMpay;

    public Utilisateur() {
    }

    private Utilisateur(Builder builder) {
        setId(builder.id);
        setCreatedAt(builder.createdAt);
        setDeletedAt(builder.deletedAt);
        setDateDernConnexion(builder.dateDernConnexion);
        setDateDernModification(builder.dateDernModification);
        setEmail(builder.email);
        setLogin(builder.login);
        setCodeExploitant(builder.codeExploitant);
        setNom(builder.nom);
        setPrenom(builder.prenom);
        setPassword(builder.password);
        setDatePasswordExpire(builder.datePasswordExpire);
        setStatutActif(builder.statutActif);
        setRole(builder.role);
        setIdUsagerGimpay(builder.idUsagerGimpay);
        setRefUsagerGIMpay(builder.refUsagerGIMpay);
    }


    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getRefUsagerGIMpay() {
        return refUsagerGIMpay;
    }

    public void setRefUsagerGIMpay(String refUsagerGIMpay) {
        this.refUsagerGIMpay = refUsagerGIMpay;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getDeletedAt() {
        return deletedAt;
    }

    public void setDeletedAt(LocalDateTime deletedAt) {
        this.deletedAt = deletedAt;
    }

    public LocalDateTime getDateDernConnexion() {
        return dateDernConnexion;
    }

    public void setDateDernConnexion(LocalDateTime dateDernConnexion) {
        this.dateDernConnexion = dateDernConnexion;
    }

    public LocalDateTime getDateDernModification() {
        return dateDernModification;
    }

    public void setDateDernModification(LocalDateTime dateDernModification) {
        this.dateDernModification = dateDernModification;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public String getCodeExploitant() {
        return codeExploitant;
    }

    public void setCodeExploitant(String codeExploitant) {
        this.codeExploitant = codeExploitant;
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

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public LocalDateTime getDatePasswordExpire() {
        return datePasswordExpire;
    }

    public void setDatePasswordExpire(LocalDateTime datePasswordExpire) {
        this.datePasswordExpire = datePasswordExpire;
    }

    public Boolean getStatutActif() {
        return statutActif;
    }

    public void setStatutActif(Boolean statutActif) {
        this.statutActif = statutActif;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    @Override
    public String toString() {
        return "Utilisateur{" +
                "id=" + id +
                ", createdAt=" + createdAt +
                ", deletedAt=" + deletedAt +
                ", dateDernConnexion=" + dateDernConnexion +
                ", dateDernModification=" + dateDernModification +
                ", email='" + email + '\'' +
                ", login='" + login + '\'' +
                ", codeExploitant='" + codeExploitant + '\'' +
                ", nom='" + nom + '\'' +
                ", prenom='" + prenom + '\'' +
                ", password='" + password + '\'' +
                ", datePasswordExpire=" + datePasswordExpire +
                ", statutActif=" + statutActif +
                ", role=" + role +
                ", idUsagerGimpay=" + idUsagerGimpay +
                ", refUsagerGIMpay='" + refUsagerGIMpay + '\'' +
                '}';
    }

    public Integer getIdUsagerGimpay() {
        return idUsagerGimpay;
    }

    public void setIdUsagerGimpay(Integer idUsagerGimpay) {
        this.idUsagerGimpay = idUsagerGimpay;
    }

    public void setIdUsagerGimpay(int idUsagerGimpay) {
        this.idUsagerGimpay = idUsagerGimpay;
    }


    public static final class Builder {
        private Integer id;
        private LocalDateTime createdAt;
        private LocalDateTime deletedAt;
        private LocalDateTime dateDernConnexion;
        private LocalDateTime dateDernModification;
        private String email;
        private String login;
        private String codeExploitant;
        private String nom;
        private String prenom;
        private String password;
        private LocalDateTime datePasswordExpire;
        private Boolean statutActif;
        private Role role;
        private Integer idUsagerGimpay;
        private String refUsagerGIMpay;

        public Builder() {
        }

        public Builder id(Integer val) {
            id = val;
            return this;
        }

        public Builder createdAt(LocalDateTime val) {
            createdAt = val;
            return this;
        }

        public Builder deletedAt(LocalDateTime val) {
            deletedAt = val;
            return this;
        }

        public Builder dateDernConnexion(LocalDateTime val) {
            dateDernConnexion = val;
            return this;
        }

        public Builder dateDernModification(LocalDateTime val) {
            dateDernModification = val;
            return this;
        }

        public Builder email(String val) {
            email = val;
            return this;
        }

        public Builder login(String val) {
            login = val;
            return this;
        }

        public Builder codeExploitant(String val) {
            codeExploitant = val;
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

        public Builder password(String val) {
            password = val;
            return this;
        }

        public Builder datePasswordExpire(LocalDateTime val) {
            datePasswordExpire = val;
            return this;
        }

        public Builder statutActif(Boolean val) {
            statutActif = val;
            return this;
        }

        public Builder role(Role val) {
            role = val;
            return this;
        }

        public Builder idUsagerGimpay(Integer val) {
            idUsagerGimpay = val;
            return this;
        }

        public Builder refUsagerGIMpay(String val) {
            refUsagerGIMpay = val;
            return this;
        }

        public Builder idUsagerGimpay(int val) {
            idUsagerGimpay = val;
            return this;
        }

        public Utilisateur build() {
            return new Utilisateur(this);
        }
    }
}
