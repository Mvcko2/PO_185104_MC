public abstract class Employee {

    private String name;
    private double baseSalary;

    protected Employee(String name, double baseSalary) {
        this.name = name;
        this.baseSalary = baseSalary;
    }

    public String getName() {
        return name;
    }

    public double getBaseSalary() {
        return baseSalary;
    }

    public abstract double calculateSalary();

    public void printPayslip() {
        System.out.printf("%s: %.2f zł%n", this.name, this.calculateSalary());
    }
}