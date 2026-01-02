package com.lab.client.controller;

import com.lab.client.model.Voiture;
import com.lab.client.service.ClientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/clients")
public class ClientController {
    
    @Autowired
    private ClientService clientService;
    
    @GetMapping("/{id}/car/rest")
    public ResponseEntity<Voiture> getCarByClientRestTemplate(@PathVariable Long id) {
        Voiture voiture = clientService.getVoitureByRestTemplate(id);
        if (voiture != null) {
            return ResponseEntity.ok(voiture);
        }
        return ResponseEntity.notFound().build();
    }
    
    @GetMapping("/{id}/car/feign")
    public ResponseEntity<Voiture> getCarByClientFeign(@PathVariable Long id) {
        Voiture voiture = clientService.getVoitureByFeign(id);
        if (voiture != null) {
            return ResponseEntity.ok(voiture);
        }
        return ResponseEntity.notFound().build();
    }
    
    @GetMapping("/{id}/car/webclient")
    public ResponseEntity<Voiture> getCarByClientWebClient(@PathVariable Long id) {
        Voiture voiture = clientService.getVoitureByWebClient(id);
        if (voiture != null) {
            return ResponseEntity.ok(voiture);
        }
        return ResponseEntity.notFound().build();
    }
}

