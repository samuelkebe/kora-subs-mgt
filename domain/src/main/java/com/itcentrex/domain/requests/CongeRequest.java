package com.itcentrex.domain.requests;

import com.itcentrex.domain.models.enums.TypeConge;

import java.time.LocalDate;

public class CongeRequest {
    private String refCollaborateur;
    private LocalDate dateDebut;
    private LocalDate dateFin;
    private String motif;
    private int nombreJours;
    private TypeConge typeConge;

    public CongeRequest() {
    }

    public String getRefCollaborateur() {
        return refCollaborateur;
    }

    public void setRefCollaborateur(String refCollaborateur) {
        this.refCollaborateur = refCollaborateur;
    }

    public LocalDate getDateDebut() {
        return dateDebut;
    }

    public void setDateDebut(LocalDate dateDebut) {
        this.dateDebut = dateDebut;
    }

    public LocalDate getDateFin() {
        return dateFin;
    }

    public void setDateFin(LocalDate dateFin) {
        this.dateFin = dateFin;
    }

    public String getMotif() {
        return motif;
    }

    public void setMotif(String motif) {
        this.motif = motif;
    }

    public int getNombreJours() {
        return nombreJours;
    }

    public void setNombreJours(int nombreJours) {
        this.nombreJours = nombreJours;
    }

    public TypeConge getTypeConge() {
        return typeConge;
    }

    public void setTypeConge(TypeConge typeConge) {
        this.typeConge = typeConge;
    }

    @Override
    public String toString() {
        return "CongeRequest{" +
                "refCollaborateur='" + refCollaborateur + '\'' +
                ", dateDebut=" + dateDebut +
                ", dateFin=" + dateFin +
                ", motif='" + motif + '\'' +
                ", nombreJours=" + nombreJours +
                ", typeConge=" + typeConge +
                '}';
    }
}
