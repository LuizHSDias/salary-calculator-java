package oop.app;

import java.util.Scanner;

import oop.entities.Employee;
import oop.services.SalaryService;

public class Programa {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.print("Nome: ");
        String name = sc.next();

        System.out.print("Salário Bruto: ");
        double grossSalary = sc.nextDouble();

        Employee employee = new Employee(name, grossSalary);

        SalaryService salaryService = new SalaryService();

        double netSalary = salaryService.netSalary(employee);
        System.out.printf("Salário líquido = %.2f%n", netSalary);

        sc.close();

    }
}