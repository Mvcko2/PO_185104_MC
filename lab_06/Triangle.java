public class Triangle extends Shape {

    private double base;
    private double height;

    public Triangle(double base, double height) {
        super("Trójkąt");
        this.base = base;
        this.height = height;
        System.out.println("Konstruktor Triangle");
    }

    @Override
    public double area() {
        return 0.5 * this.base * this.height;
    }
}