package com.itcentrex.domain.models;


import com.itcentrex.domain.models.enums.TypeActivite;

public class Activite {
    private String libelle;
    private String description;
    private TypeActivite type;
    private String refAbonnement;
    private Terminal terminal;


    public Activite() {
    }

    private Activite(Builder builder) {
        setLibelle(builder.libelle);
        setDescription(builder.description);
        setType(builder.type);
        setRefAbonnement(builder.refAbonnement);
        setTerminal(builder.terminal);
    }


    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public TypeActivite getType() {
        return type;
    }

    public void setType(TypeActivite type) {
        this.type = type;
    }

    public String getRefAbonnement() {
        return refAbonnement;
    }

    public void setRefAbonnement(String refAbonnement) {
        this.refAbonnement = refAbonnement;
    }

    public Terminal getTerminal() {
        return terminal;
    }

    public void setTerminal(Terminal terminal) {
        this.terminal = terminal;
    }

    @Override
    public String toString() {
        return "Activite{" +
                "libelle='" + libelle + '\'' +
                ", description='" + description + '\'' +
                ", type=" + type +
                ", refAbonnement='" + refAbonnement + '\'' +
                ", terminal=" + terminal +
                '}';
    }

    public static final class Builder {
        private String libelle;
        private String description;
        private TypeActivite type;
        private String refAbonnement;
        private Terminal terminal;

        public Builder() {
        }

        public Builder libelle(String val) {
            libelle = val;
            return this;
        }

        public Builder description(String val) {
            description = val;
            return this;
        }

        public Builder type(TypeActivite val) {
            type = val;
            return this;
        }

        public Builder refAbonnement(String val) {
            refAbonnement = val;
            return this;
        }

        public Builder terminal(Terminal val) {
            terminal = val;
            return this;
        }

        public Activite build() {
            return new Activite(this);
        }
    }
}
