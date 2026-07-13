package com.devsuperior.desafio.services;

import org.springframework.stereotype.Service;

@Service
public class TaxaService {

    public double taxa(double amount){
        return amount * 0.2;
    }

}