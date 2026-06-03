package oop.services;

import oop.entities.Employee;

public class SalaryService {

    private TaxaService taxaService;
    private PensionService pensionService;

    public SalaryService(TaxaService taxaService, PensionService pensionService){
        this.taxaService = taxaService;
        this.pensionService = pensionService;
    }

    public double netSalary(Employee employee) {
        return employee.getGrossSalary() - taxaService.taxa(employee.getGrossSalary())
                - pensionService.discount(employee.getGrossSalary());
    }
}