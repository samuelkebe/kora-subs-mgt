package com.itcentrex.domain.services;

import com.itcentrex.domain.apiRequest.MailRequest;
import com.itcentrex.domain.ddd.DomaineService;
import com.itcentrex.domain.exceptions.BadRequestException;
import com.itcentrex.domain.exceptions.EntityAlreadyExistsException;
import com.itcentrex.domain.models.Collaborateur;
import com.itcentrex.domain.models.Utilisateur;
import com.itcentrex.domain.models.enums.StatutCollaborateur;
import com.itcentrex.domain.models.enums.TypeCollaborateur;
import com.itcentrex.domain.ports.driver.CollaborateurPort;
import com.itcentrex.domain.ports.driver.UtilisateurPortDriving;
import com.itcentrex.domain.ports.driving.CollaborateurRepo;
import com.itcentrex.domain.ports.driving.recipients.CongeRecipient;
import com.itcentrex.domain.ports.driving.recipients.NotifyRecipient;
import com.itcentrex.domain.ports.driving.recipients.PointageRecipient;
import com.itcentrex.domain.requests.CollaborateurRequest;
import com.itcentrex.domain.requests.CongeRequest;
import com.itcentrex.domain.requests.PointageRequest;
import com.itcentrex.domain.utils.AppUtils;
import com.itcentrex.domain.utils.RandomPasswordGenerator;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@DomaineService
public class CollaborateurService implements CollaborateurPort {
    private CollaborateurRepo collaborateurRepo;
    private final UtilisateurPortDriving utilisateurPortDriving;
    private final NotifyRecipient notifyRecipient;
    private final PointageRecipient pointageRecipient;
    private final CongeRecipient congeRecipient;


    public CollaborateurService(CollaborateurRepo collaborateurRepo, UtilisateurPortDriving utilisateurPortDriving, NotifyRecipient notifyRecipient, PointageRecipient pointageRecipient, CongeRecipient congeRecipient) {
        this.collaborateurRepo = collaborateurRepo;
        this.utilisateurPortDriving = utilisateurPortDriving;
        this.notifyRecipient = notifyRecipient;
        this.pointageRecipient = pointageRecipient;
        this.congeRecipient = congeRecipient;
    }

    @Override
    public void enrolerCollaborateur(CollaborateurRequest collaborateurRequest) {
        if (collaborateurRequest.getNom() == null || collaborateurRequest.getNom().isEmpty()) {
            throw new BadRequestException("Nom requis");
        }
        if ((collaborateurRequest.getTelephone() == null)) {
            throw new BadRequestException("Téléphone requis");
        }
        if (collaborateurRequest.getPrenom() == null || collaborateurRequest.getPrenom().isEmpty()) {
            throw new BadRequestException("Prénom requis");
        }

        if (collaborateurRequest.getEmailProfessionnelle() == null || collaborateurRequest.getEmailProfessionnelle().isEmpty()) {
            throw new BadRequestException("Email professionnelle requise");
        }

        Collaborateur collaborateurExist = collaborateurRepo.findByEmail(collaborateurRequest.getEmailProfessionnelle());
        if (collaborateurExist != null) {
            throw new EntityAlreadyExistsException("Un utilisateur existe déjà avec cet email");
        }

        Collaborateur collaborateur = new Collaborateur.Builder()
                .nom(collaborateurRequest.getNom())
                .prenom(collaborateurRequest.getPrenom())
                .telephone(collaborateurRequest.getTelephone())
                .emailProfessionnelle(collaborateurRequest.getEmailProfessionnelle())
                .refCollaborateur(collaborateurRequest.getRefCollaborateur())
                .statutCollaborateur(StatutCollaborateur.ACTIF)
                .typeCollaborateur(collaborateurRequest.getTypeCollaborateur())
                .dateCreation(LocalDateTime.now())
                .build();

        collaborateurRepo.saveCollaborateur(collaborateur);

        String password = RandomPasswordGenerator.generateDefault(8);

        Utilisateur userSave = utilisateurPortDriving.createUtilisateur(
                new Utilisateur.Builder()
                        .login(collaborateur.getEmailProfessionnelle())
                        .password(password)
                        .refCollaborateur(collaborateur.getRefCollaborateur())
                        .build()
        );

        if (collaborateur.getTypeCollaborateur() == TypeCollaborateur.STAGIAIRE || collaborateur.getTypeCollaborateur() == TypeCollaborateur.EMPLOYE) {
            envoyerAccesCollaborateur(userSave.getLogin(), password);
        }



    }

    @Override
    public void pointer(PointageRequest pointageRequest) {
        pointageRecipient.pointer(pointageRequest);
    }

    @Override
    public void demanderConge(CongeRequest congeRequest) {
        congeRecipient.creerConge(congeRequest);
    }

    private void envoyerAccesCollaborateur(String email, String password) {
        try {
            MailRequest mailRequest = new MailRequest();

            Map<String, String> messageParams = new HashMap<>();
            messageParams.put("{{LOGIN}}", email);
            messageParams.put("{{PASSWORD}}", password);
            mailRequest.setRecipients(new String[]{email});
            mailRequest.setObject("Bienvenue sur votre espace collaborateur.");
//            String content = "Bonjour,\n\n" +
//                    "Votre compte marchand a été créé avec succès. Voici vos informations de connexion :\n\n" +
//                    "Login : " + merchantRequest.getEmail() + "\n" +
//                    "Mot de passe : {{PASSWORD}}\n\n" + password +
//                    "Veuillez vous connecter à votre espace marchand pour gérer vos transactions et votre profil.\n\n" +
//                    "Cordialement,\n" +
//                    "L'équipe de support";
            String content = notifyRecipient.formatMail("inscription-collaborateur.html", messageParams);
            mailRequest.setContent(content);
            if (content == null || content.isBlank()) {
                throw new RuntimeException("Le contenu du mail est vide ou le template est introuvable");
            }

            mailRequest.setContent(content);
//            notifyRecipient.envoyerMail(mailRequest);
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Une erreur est survenue");
        }
    }

}
