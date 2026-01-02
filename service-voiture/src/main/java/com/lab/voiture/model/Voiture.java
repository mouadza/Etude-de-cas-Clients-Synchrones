package com.lab.voiture.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Voiture {
    private Long id;
    private String marque;
    private String modele;
    private Long clientId;
}

