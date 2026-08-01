package com.itcentrex.domain.ports.driving;


import com.itcentrex.domain.models.Collaborateur;

public interface CollaborateurRepo {

	Collaborateur saveCollaborateur(Collaborateur collaborateur);
	Collaborateur findByEmail(String email);
}
