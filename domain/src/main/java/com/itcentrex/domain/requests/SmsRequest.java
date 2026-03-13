package com.itcentrex.domain.requests;


public class SmsRequest {
    private String message;
    private String destinataire;

    public SmsRequest(String message, String destinataire) {
        this.message = message;
        this.destinataire = destinataire;
    }

    public SmsRequest() {
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getDestinataire() {
        return destinataire;
    }

    public void setDestinataire(String destinataire) {
        this.destinataire = destinataire;
    }

    @Override
    public String toString() {
        return "SmsRequest{" +
                "message='" + message + '\'' +
                ", destinataire='" + destinataire + '\'' +
                '}';
    }
}
