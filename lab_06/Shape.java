public abstract class Shape {

    private String name;

    protected Shape(String name) {
        this.name = name;
        System.out.println("Konstruktor Shape");
    }

    public String getName() {
        return name;
    }

    public abstract double area();

    public void printInformation() {
        System.out.printf("%s: %.2f%n", this.name, this.area());
    }
}