package oop.app;

import java.util.Scanner;
import oop.entities.Employee;
import oop.services.BrazilTaxaService;
import oop.services.PensionService;
import oop.services.SalaryService;
import oop.services.TaxaService;

public class Programa {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.print("Nome: ");
        String name = sc.next();

        System.out.print("Salário Bruto: ");
        double grossSalary = sc.nextDouble();

        Employee employee = new Employee(name, grossSalary);

        TaxaService taxaService = new BrazilTaxaService();
        PensionService pensionService = new PensionService();

        SalaryService salaryService = new SalaryService(taxaService, pensionService);

        double netSalary = salaryService.netSalary(employee);
        System.out.printf("Salário líquido = %.2f%n", netSalary);

        sc.close();

    }
}