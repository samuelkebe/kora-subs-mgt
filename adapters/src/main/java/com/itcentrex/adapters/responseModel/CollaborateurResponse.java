package com.itcentrex.adapters.responseModel;

import com.itcentrex.adapters.entites.CollaborateurEntity;
import lombok.*;

import java.time.LocalDateTime;

@Setter
@Getter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class CollaborateurResponse {
    private Integer id;
    private String refCollaborateur;
    private LocalDateTime dateCreation;
    private String nom;
    private String prenom;
    private String telephone;
    private String emailProfessionnelle;



    public static CollaborateurResponse toResponse(CollaborateurEntity collaborateur) {
        return CollaborateurResponse.builder()
                .refCollaborateur(collaborateur.getRefCollaborateur())
                .dateCreation(collaborateur.getDateCreation())
                .nom(collaborateur.getNom())
                .prenom(collaborateur.getPrenom())
                .telephone(collaborateur.getTelephone())
                .emailProfessionnelle(collaborateur.getEmailProfessionnelle())
                .build();
    }



}
