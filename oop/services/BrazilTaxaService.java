package oop.services;

public class BrazilTaxaService extends TaxaService {
    @Override
     public double taxa(double amount){
        return amount * 0.3;
    }
}