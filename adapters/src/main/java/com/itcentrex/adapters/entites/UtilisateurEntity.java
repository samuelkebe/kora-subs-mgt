package com.itcentrex.adapters.entites;

import com.itcentrex.domain.models.Utilisateur;
import com.itcentrex.domain.models.enums.Role;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Builder
@AllArgsConstructor
//@NoArgsConstructor
@Getter
@Setter
@ToString
@Table(name = "user")
public class UtilisateurEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private LocalDateTime createdAt;
    private LocalDateTime deletedAt;
    private LocalDateTime dateDernConnexion;
    private LocalDateTime dateDernModification;
    private String login;
    private String codeExploitant;
    private String nom;
    private String prenom;
    private String password;
    private LocalDateTime datePasswordExpire;
    @Setter
    private Boolean statutActif;
    @Enumerated(EnumType.STRING)
    private Role role;
    @Column(unique = true)
    private String refAbonnement;
    private Integer idAbonnement;
    private boolean isFisrtConnection;

    public UtilisateurEntity() {
    }

    public static UtilisateurEntity toEntity(Utilisateur utilisateur) {
        return UtilisateurEntity.builder()
                .id(utilisateur.getId())
                .createdAt(utilisateur.getCreatedAt())
                .deletedAt(utilisateur.getDeletedAt())
                .dateDernConnexion(utilisateur.getDateDernConnexion())
                .dateDernModification(utilisateur.getDateDernModification())
                .login(utilisateur.getLogin())
                .password(utilisateur.getPassword())
                .datePasswordExpire(utilisateur.getDatePasswordExpire())
                .statutActif(utilisateur.getStatutActif())
                .role(utilisateur.getRole())
                .isFisrtConnection(utilisateur.isFisrtConnection())
                .build();
    }

    public Utilisateur toDomain() {
        return new Utilisateur.Builder()
                .id(id)
                .createdAt(createdAt)
                .deletedAt(deletedAt)
                .dateDernConnexion(dateDernConnexion)
                .dateDernModification(dateDernModification)
                .login(login)
                .password(password)
                .datePasswordExpire(datePasswordExpire)
                .statutActif(statutActif)
                .role(role)
                .isFisrtConnection(isFisrtConnection)
                .build();
    }

//    public UtilisateurSlim toDomainSlim() {
//        return new UtilisateurSlim.Builder()
//                .id(id)
//                .codeExploitant(codeExploitant)
//                .email(email)
//                .login(login)
//                .nom(nom)
//                .prenom(prenom)
//                .build();
//    }

}
