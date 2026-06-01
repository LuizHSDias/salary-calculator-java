package oop.services;

import oop.entities.Employee;

public class SalaryService {

    // FORMA ERRADA!!
    TaxaService taxaService = new TaxaService();
    PensionService pensionService = new PensionService();

    public double netSalary(Employee employee) {
        return employee.getGrossSalary() - taxaService.taxa(employee.getGrossSalary()) - pensionService.discount(employee.getGrossSalary());
    }
}
