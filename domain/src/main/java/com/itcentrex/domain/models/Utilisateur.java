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
    private boolean isFisrtConnection;

	public Utilisateur() {
	}

    private Utilisateur(Builder builder) {
        setId(builder.id);
        setCreatedAt(builder.createdAt);
        setDeletedAt(builder.deletedAt);
        setDateDernConnexion(builder.dateDernConnexion);
        setDateDernModification(builder.dateDernModification);
        setLogin(builder.login);
        setPassword(builder.password);
        setDatePasswordExpire(builder.datePasswordExpire);
        setStatutActif(builder.statutActif);
        setRole(builder.role);

        setFisrtConnection(builder.isFisrtConnection);
    }

    public boolean isFisrtConnection() {
        return isFisrtConnection;
    }

    public void setFisrtConnection(boolean fisrtConnection) {
        isFisrtConnection = fisrtConnection;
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





    @Override
    public String toString() {
        return "Utilisateur{" +
                "id=" + id +
                ", createdAt=" + createdAt +
                ", deletedAt=" + deletedAt +
                ", dateDernConnexion=" + dateDernConnexion +
                ", dateDernModification=" + dateDernModification +
                ", login='" + login + '\'' +
                ", password='" + password + '\'' +
                ", datePasswordExpire=" + datePasswordExpire +
                ", statutActif=" + statutActif +
                ", role=" + role +
                ", isFisrtConnection=" + isFisrtConnection +
                '}';
    }


    public static final class Builder {
        private Integer id;
        private LocalDateTime createdAt;
        private LocalDateTime deletedAt;
        private LocalDateTime dateDernConnexion;
        private LocalDateTime dateDernModification;
        private String email;
        private String login;
        private String password;
        private LocalDateTime datePasswordExpire;
        private Boolean statutActif;
        private Role role;
        private boolean isFisrtConnection;

        public Builder() {
        }


        public Builder id(Integer id) {
            this.id = id;
            return this;
        }

        public Builder createdAt(LocalDateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        public Builder deletedAt(LocalDateTime deletedAt) {
            this.deletedAt = deletedAt;
            return this;
        }

        public Builder dateDernConnexion(LocalDateTime dateDernConnexion) {
            this.dateDernConnexion = dateDernConnexion;
            return this;
        }

        public Builder dateDernModification(LocalDateTime dateDernModification) {
            this.dateDernModification = dateDernModification;
            return this;
        }

        public Builder email(String email) {
            this.email = email;
            return this;
        }

        public Builder login(String login) {
            this.login = login;
            return this;
        }


        public Builder password(String password) {
            this.password = password;
            return this;
        }

        public Builder datePasswordExpire(LocalDateTime datePasswordExpire) {
            this.datePasswordExpire = datePasswordExpire;
            return this;
        }

        public Builder statutActif(Boolean statutActif) {
            this.statutActif = statutActif;
            return this;
        }

        public Builder role(Role role) {
            this.role = role;
            return this;
        }


        public Builder isFisrtConnection(boolean val) {
            isFisrtConnection = val;
            return this;
        }


        public Utilisateur build() {
            return new Utilisateur(this);
        }
    }
}
