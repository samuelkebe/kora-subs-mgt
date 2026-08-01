package com.itcentrex.adapters.ports.driving.repositories;

import com.itcentrex.adapters.entites.CollaborateurEntity;
import com.itcentrex.domain.models.Collaborateur;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CollaborateurRepository extends JpaRepository<CollaborateurEntity, Integer> {
    Optional<CollaborateurEntity> findByEmailProfessionnelle(String emailProfessionnelle);
    Optional<CollaborateurEntity> findByRefCollaborateur(String refCollaborateur);
}
