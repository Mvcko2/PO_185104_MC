public class Administrator extends Employee {
    private double fixedSalary;

    public Administrator(String name, double fixedSalary) {
        super(name);
        this.fixedSalary = fixedSalary;
    }

    @Override
    public double calculateSalary() {
        return fixedSalary;
    }
}