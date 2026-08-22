package com.itcentrex.domain.ports.driver;


import com.itcentrex.domain.requests.CollaborateurRequest;
import com.itcentrex.domain.requests.CongeRequest;
import com.itcentrex.domain.requests.PointageRequest;

public interface CollaborateurPort {
    void enrolerCollaborateur(CollaborateurRequest collaborateurRequest);
    void pointer(PointageRequest pointageRequest);
    void demanderConge(CongeRequest congeRequest);

}
