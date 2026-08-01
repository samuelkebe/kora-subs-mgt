package com.itcentrex.adapters.ports.driving.impl;


import com.itcentrex.adapters.entites.CollaborateurEntity;
import com.itcentrex.adapters.ports.driving.repositories.CollaborateurRepository;
import com.itcentrex.domain.models.Collaborateur;
import com.itcentrex.domain.ports.driving.CollaborateurRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class CollaborateurPortDrivingImpl implements CollaborateurRepo {
	@Autowired
	private CollaborateurRepository collaborateurRepository;


	@Override
	public Collaborateur saveCollaborateur(Collaborateur collaborateur) {
		return collaborateurRepository.save(CollaborateurEntity.toEntity(collaborateur)).toDomain();
	}

	@Override
	public Collaborateur findByEmail(String email) {
		return collaborateurRepository.findByEmailProfessionnelle(email).map(CollaborateurEntity::toDomain).orElse(null);
	}
}
