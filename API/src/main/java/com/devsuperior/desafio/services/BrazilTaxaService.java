package com.devsuperior.desafio.services;

import org.springframework.stereotype.Service;

@Service
public class BrazilTaxaService extends TaxaService {
    
    @Override
     public double taxa(double amount){
        return amount * 0.3;
    }

}