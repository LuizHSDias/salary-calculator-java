package com.devsuperior.desafio.services;

import org.springframework.stereotype.Service;
import com.devsuperior.desafio.entities.Employee;

@Service
public class SalaryService {

    private TaxaService taxaService;
    private PensionService pensionService;

    public SalaryService(TaxaService taxaService, PensionService pensionService) {
        this.taxaService = taxaService;
        this.pensionService = pensionService;
    }

    public double netSalary(Employee employee) {
        return employee.getGrossSalary() - taxaService.taxa(employee.getGrossSalary())
                - pensionService.discount(employee.getGrossSalary());
    }
}