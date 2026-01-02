package com.lab.client.service;

import com.lab.client.model.Voiture;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

@Service
public class ClientService {
    
    @Autowired
    private RestTemplateService restTemplateService;
    
    @Autowired
    private VoitureFeignClient voitureFeignClient;
    
    @Autowired
    private WebClient webClient;
    
    public Voiture getVoitureByRestTemplate(Long clientId) {
        return restTemplateService.getVoiture(clientId);
    }
    
    public Voiture getVoitureByFeign(Long clientId) {
        return voitureFeignClient.getVoitureByClientId(clientId);
    }
    
    public Voiture getVoitureByWebClient(Long clientId) {
        // Utilisation en mode synchrone avec block() pour le lab
        return webClient.get()
                .uri("/api/cars/byClient/{clientId}", clientId)
                .retrieve()
                .bodyToMono(Voiture.class)
                .block();
    }
}

