package poo.employee;

public class Employee {
    public String name;
    public double glossSalary;
    public double tax;
    double percent;

    public double netSalary(){
        double n = (glossSalary - tax);
        return n;
    }
    public double increaseSalary(){
        double p = (glossSalary * percent) / 100;
        glossSalary += p;
        return netSalary();
    }
}
