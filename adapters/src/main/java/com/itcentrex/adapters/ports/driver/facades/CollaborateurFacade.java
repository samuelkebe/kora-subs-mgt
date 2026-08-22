package com.itcentrex.adapters.ports.driver.facades;

import com.itcentrex.domain.ports.driver.CollaborateurPort;
import com.itcentrex.domain.requests.CollaborateurRequest;
import com.itcentrex.domain.requests.CongeRequest;
import com.itcentrex.domain.requests.PointageRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
public class CollaborateurFacade {

    @Autowired
    private CollaborateurPort collaborateurPortDriver;

    @Transactional
    public void enrolerCollaborateur(CollaborateurRequest collaborateurRequest) {
        collaborateurPortDriver.enrolerCollaborateur(collaborateurRequest);
    }

    @Transactional
    public void pointer(PointageRequest pointageRequest) {
        collaborateurPortDriver.pointer(pointageRequest);
    }

    @Transactional
    public void demanderConge(CongeRequest congeRequest) {
        collaborateurPortDriver.demanderConge(congeRequest);
    }

}
