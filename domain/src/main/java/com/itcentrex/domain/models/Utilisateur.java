package com.itcentrex.domain.models;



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
	private String login;
	private String password;
	private LocalDateTime datePasswordExpire;
	private Boolean statutActif;
	private Role role;
    private String refCollaborateur;

	public Utilisateur() {
	}

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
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

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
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

    public String getRefCollaborateur() {
        return refCollaborateur;
    }

    public void setRefCollaborateur(String refCollaborateur) {
        this.refCollaborateur = refCollaborateur;
    }

    private Utilisateur(Builder builder) {
        id = builder.id;
        createdAt = builder.createdAt;
        deletedAt = builder.deletedAt;
        dateDernConnexion = builder.dateDernConnexion;
        dateDernModification = builder.dateDernModification;
        login = builder.login;
        password = builder.password;
        datePasswordExpire = builder.datePasswordExpire;
        statutActif = builder.statutActif;
        role = builder.role;
        refCollaborateur = builder.refCollaborateur;
    }


    public static final class Builder {
        private Integer id;
        private LocalDateTime createdAt;
        private LocalDateTime deletedAt;
        private LocalDateTime dateDernConnexion;
        private LocalDateTime dateDernModification;
        private String login;
        private String password;
        private LocalDateTime datePasswordExpire;
        private Boolean statutActif;
        private Role role;
        private String refCollaborateur;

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

        public Builder login(String val) {
            login = val;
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

        public Builder refCollaborateur(String val) {
            refCollaborateur = val;
            return this;
        }

        public Utilisateur build() {
            return new Utilisateur(this);
        }
    }
}
