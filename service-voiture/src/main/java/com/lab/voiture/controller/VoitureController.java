package com.lab.voiture.controller;

import com.lab.voiture.model.Voiture;
import com.lab.voiture.service.VoitureService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/cars")
public class VoitureController {
    
    @Autowired
    private VoitureService voitureService;
    
    @GetMapping("/byClient/{clientId}")
    public ResponseEntity<Voiture> getVoitureByClientId(@PathVariable Long clientId) {
        Voiture voiture = voitureService.getVoitureByClientId(clientId);
        
        if (voiture != null) {
            return ResponseEntity.ok(voiture);
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}

