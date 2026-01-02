package com.lab.voiture.service;

import com.lab.voiture.model.Voiture;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class VoitureService {
    
    // Base de données en mémoire pour le lab
    private static final Map<Long, Voiture> voitures = new HashMap<>();
    
    static {
        voitures.put(1L, new Voiture(1L, "Toyota", "Yaris", 1L));
        voitures.put(2L, new Voiture(2L, "Renault", "Clio", 2L));
        voitures.put(3L, new Voiture(3L, "Peugeot", "208", 3L));
        voitures.put(4L, new Voiture(4L, "Citroën", "C3", 4L));
        voitures.put(5L, new Voiture(5L, "Volkswagen", "Polo", 5L));
    }
    
    public Voiture getVoitureByClientId(Long clientId) {
        // Simulation d'un délai de traitement (20ms)
        try {
            Thread.sleep(20);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        return voitures.get(clientId);
    }
}

