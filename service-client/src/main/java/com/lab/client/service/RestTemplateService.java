package com.lab.client.service;

import com.lab.client.model.Voiture;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class RestTemplateService {
    
    private static final String SERVICE_VOITURE_URL = "http://service-voiture";
    
    private final RestTemplate restTemplate;
    
    @Autowired
    public RestTemplateService(@LoadBalanced RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }
    
    public Voiture getVoiture(Long clientId) {
        String url = SERVICE_VOITURE_URL + "/api/cars/byClient/" + clientId;
        ResponseEntity<Voiture> response = restTemplate.getForEntity(url, Voiture.class);
        return response.getBody();
    }
}

