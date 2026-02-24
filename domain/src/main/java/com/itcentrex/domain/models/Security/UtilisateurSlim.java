package com.itcentrex.domain.models.Security;



import com.itcentrex.domain.models.enums.Role;

import java.io.Serializable;


public class UtilisateurSlim implements Principal, Serializable {

    private static final long serialVersionUID = 5104544334659376326L;
    private Integer id;
    String codeExploitant;
    String email;
    String login;
    String nom;
    String prenom;
    String password;
    private Role role;


    public UtilisateurSlim() {
    }

    private UtilisateurSlim(Builder builder) {
        setId(builder.id);
        setCodeExploitant(builder.codeExploitant);
        setEmail(builder.email);
        setLogin(builder.login);
        setNom(builder.nom);
        setPrenom(builder.prenom);
        setPassword(builder.password);
        setRole(builder.role);
    }


    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    public String getPageAccueil() {
        return null;
    }

    @Override
    public String userInfos() {
        return Principal.super.userInfos();
    }

    @Override
    public String fullName() {
        return Principal.super.fullName();
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }


    public String getCodeExploitant() {
        return codeExploitant;
    }

    public void setCodeExploitant(String codeExploitant) {
        this.codeExploitant = codeExploitant;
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

    @Override
    public Boolean getStatutActif() {
        return null;
    }


    public static final class Builder {
        private Integer id;
        String codeExploitant;
        String email;
        String login;
        String nom;
        String prenom;
        String password;
        private Role role;

        public Builder() {
        }

        public Builder id(Integer val) {
            id = val;
            return this;
        }

        public Builder codeExploitant(String val) {
            codeExploitant = val;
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

        public Builder role(Role val) {
            role = val;
            return this;
        }

        public UtilisateurSlim build() {
            return new UtilisateurSlim(this);
        }
    }
}
