package com.itcentrex.adapters.ports.driver.controller;

import com.itcentrex.adapters.ports.driver.apiException.ResponseApi;
import com.itcentrex.adapters.ports.driver.facades.CollaborateurFacade;
import com.itcentrex.domain.requests.CollaborateurRequest;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@Tag(name = "Gestion des collaborateurs")
@RequestMapping("/api/v1/collaborateurs")
public class CollaborateurController {

    private static final Logger log = LoggerFactory.getLogger(CollaborateurController.class);
    private final CollaborateurFacade collaborateurFacade;

    public CollaborateurController(CollaborateurFacade collaborateurFacade) {
        this.collaborateurFacade = collaborateurFacade;
    }

    @PostMapping
    public ResponseEntity<ResponseApi> enrolerCollaborateur(@RequestBody CollaborateurRequest request) {
        log.info("CollaborateurRequest : {}", request.toString());
        collaborateurFacade.enrolerCollaborateur(request);
        return new ResponseEntity<>(new ResponseApi("Success", HttpStatus.OK.value(), null), HttpStatus.OK);
    }
}
