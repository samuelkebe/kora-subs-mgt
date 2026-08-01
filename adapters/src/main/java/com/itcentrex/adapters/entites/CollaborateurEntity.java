package com.itcentrex.adapters.entites;

import jakarta.persistence.*;
import lombok.*;
import com.itcentrex.domain.models.Collaborateur;
import com.itcentrex.domain.models.enums.StatutCollaborateur;
import com.itcentrex.domain.models.enums.TypeCollaborateur;

import java.time.LocalDateTime;

@Setter
@Getter
@Entity
@Builder
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Table(name = "collaborateur")
public class CollaborateurEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String refCollaborateur;
    private LocalDateTime dateCreation;
    private String nom;
    private String prenom;
    private String telephone;
    private String emailProfessionnelle;
    @Enumerated(EnumType.STRING)
    private StatutCollaborateur statutCollaborateur;
    @Enumerated(EnumType.STRING)
    private TypeCollaborateur typeCollaborateur;
    @OneToOne
    @JoinColumn(name = "utilisateur_collaborateur_id")
    private UtilisateurEntity utilisateurCollaborateur;


    public static CollaborateurEntity toEntity (Collaborateur collaborateur) {
        return CollaborateurEntity.builder()
                .id(collaborateur.getId())
                .refCollaborateur(collaborateur.getRefCollaborateur())
                .dateCreation(collaborateur.getDateCreation())
                .nom(collaborateur.getNom())
                .prenom(collaborateur.getPrenom())
                .telephone(collaborateur.getTelephone())
                .emailProfessionnelle(collaborateur.getEmailProfessionnelle())
                .statutCollaborateur(collaborateur.getStatutCollaborateur())
                .typeCollaborateur(collaborateur.getTypeCollaborateur())
                .utilisateurCollaborateur(collaborateur.getUtilisateurCollaborateur() != null ? UtilisateurEntity.toEntity(collaborateur.getUtilisateurCollaborateur()) : null)
                .build();

    }

    public Collaborateur toDomain() {
        return new Collaborateur.Builder()
                .id(id)
                .refCollaborateur(refCollaborateur)
                .dateCreation(dateCreation)
                .nom(nom)
                .prenom(prenom)
                .telephone(telephone)
                .emailProfessionnelle(emailProfessionnelle)
                .statutCollaborateur(statutCollaborateur)
                .typeCollaborateur(typeCollaborateur)
                .utilisateurCollaborateur(utilisateurCollaborateur != null ? utilisateurCollaborateur.toDomain() : null)
                .build();

    }


}
