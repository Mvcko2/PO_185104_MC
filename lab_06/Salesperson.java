public class Salesperson extends Employee {

    private double commissionRate;
    private double salesAmount;

    public Salesperson(String name, double baseSalary, double commissionRate, double salesAmount) {
        super(name, baseSalary);
        this.commissionRate = commissionRate;
        this.salesAmount = salesAmount;
    }

    @Override
    public double calculateSalary() {
        return getBaseSalary() + (this.commissionRate * this.salesAmount);
    }
}