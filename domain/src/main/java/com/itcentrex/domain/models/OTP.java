package com.itcentrex.domain.models;




import com.itcentrex.domain.models.enums.StatutOtp;

import java.time.LocalDateTime;

public class OTP {
    private Integer id;
    private LocalDateTime dateValidite;
    private LocalDateTime dateCreation;
    private StatutOtp statutOtp;
    private String code;
    private String numeroTelephoneRecepteur;
    private String adresseMailRecepteur;

    private OTP(Builder builder) {
        setId(builder.id);
        setDateValidite(builder.dateValidite);
        setDateCreation(builder.dateCreation);
        setStatutOtp(builder.statutOtp);
        setCode(builder.code);
        setNumeroTelephoneRecepteur(builder.numeroTelephoneRecepteur);
        setAdresseMailRecepteur(builder.adresseMailRecepteur);
    }


    public String getNumeroTelephoneRecepteur() {
        return numeroTelephoneRecepteur;
    }

    public void setNumeroTelephoneRecepteur(String numeroTelephoneRecepteur) {
        this.numeroTelephoneRecepteur = numeroTelephoneRecepteur;
    }

    public String getAdresseMailRecepteur() {
        return adresseMailRecepteur;
    }

    public void setAdresseMailRecepteur(String adresseMailRecepteur) {
        this.adresseMailRecepteur = adresseMailRecepteur;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public LocalDateTime getDateValidite() {
        return dateValidite;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public void setDateValidite(LocalDateTime dateValidite) {
        this.dateValidite = dateValidite;
    }

    public LocalDateTime getDateCreation() {
        return dateCreation;
    }

    public void setDateCreation(LocalDateTime dateCreation) {
        this.dateCreation = dateCreation;
    }

    public StatutOtp getStatutOtp() {
        return statutOtp;
    }

    public void setStatutOtp(StatutOtp statutOtp) {
        this.statutOtp = statutOtp;
    }


    public static final class Builder {
        private LocalDateTime dateValidite;
        private LocalDateTime dateCreation;
        private StatutOtp statutOtp;
        private String code;
        private String numeroTelephoneRecepteur;
        private String adresseMailRecepteur;
        private Integer id;

        public Builder() {
        }

        public Builder dateValidite(LocalDateTime val) {
            dateValidite = val;
            return this;
        }

        public Builder dateCreation(LocalDateTime val) {
            dateCreation = val;
            return this;
        }

        public Builder statutOtp(StatutOtp val) {
            statutOtp = val;
            return this;
        }


        public Builder code(String val) {
            code = val;
            return this;
        }

        public Builder numeroTelephoneRecepteur(String val) {
            numeroTelephoneRecepteur = val;
            return this;
        }

        public Builder adresseMailRecepteur(String val) {
            adresseMailRecepteur = val;
            return this;
        }




        public OTP build() {
            return new OTP(this);
        }

        public Builder id(Integer val) {
            id = val;
            return this;
        }
    }

    @Override
    public String toString() {
        return "OTP{" +
                "id=" + id +
                ", dateValidite=" + dateValidite +
                ", dateCreation=" + dateCreation +
                ", statutOtp=" + statutOtp +
                ", code='" + code + '\'' +
                ", numeroTelephoneRecepteur='" + numeroTelephoneRecepteur + '\'' +
                ", adresseMailRecepteur='" + adresseMailRecepteur + '\'' +
                '}';
    }
}
