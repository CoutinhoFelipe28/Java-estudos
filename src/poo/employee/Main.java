package poo.employee;

import java.util.Scanner;

public class Main {
    static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        Employee employee = new Employee();
        System.out.println("Name: ");
        employee.name = sc.nextLine();
        System.out.println("Gross Salary: ");
        employee.glossSalary = sc.nextDouble();
        System.out.println("Tax: ");
        employee.tax = sc.nextDouble();

        System.out.println("Employee: " + employee.name + " $" + employee.netSalary());
        System.out.println();
        System.out.println("Which percentage to increase salary? ");
        employee.percent = sc.nextDouble();
        System.out.println("Update data: " + employee.name + " $" + employee.increaseSalary());

    }
}
