package com.itcentrex.domain.requests;

public class PointageRequest {
    private String latitude;
    private String longitude;
    private String motif;
    private String refCollaborateur;

    public PointageRequest() {
    }

    public String getLatitude() {
        return latitude;
    }

    public void setLatitude(String latitude) {
        this.latitude = latitude;
    }

    public String getLongitude() {
        return longitude;
    }

    public void setLongitude(String longitude) {
        this.longitude = longitude;
    }

    public String getMotif() {
        return motif;
    }

    public void setMotif(String motif) {
        this.motif = motif;
    }

    public String getRefCollaborateur() {
        return refCollaborateur;
    }

    public void setRefCollaborateur(String refCollaborateur) {
        this.refCollaborateur = refCollaborateur;
    }
}
