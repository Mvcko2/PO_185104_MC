public class Developer extends Employee {
    private double baseSalary;
    private double projectBonus;

    public Developer(String name, double baseSalary, double projectBonus) {
        super(name);
        this.baseSalary = baseSalary;
        this.projectBonus = projectBonus;
    }

    @Override
    public double calculateSalary() {
        return baseSalary + projectBonus;
    }
}