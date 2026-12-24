package BLC;
public class TaxUtil

{

    public static double calculateTax(Employee e) {
        return e.calculateGrossSalary() > 50000
                ? e.calculateGrossSalary() * 0.20
                : e.calculateGrossSalary() * 0.05;
    }

    public static double calculateTax(Manager m) {
        return m.calculateGrossSalary() > 50000  ? m.calculateGrossSalary() * 0.20 : m.calculateGrossSalary() * 0.05;
    }

    public static double calculateTax(Trainer t) {
        return t.calculateGrossSalary() > 50000
                ? t.calculateGrossSalary() * 0.20
                : t.calculateGrossSalary() * 0.05;
    }

    public static double calculateTax(Sourcing s) {
        return s.calculateGrossSalary() > 50000
                ? s.calculateGrossSalary() * 0.20
                : s.calculateGrossSalary()* 0.05;
    }
}