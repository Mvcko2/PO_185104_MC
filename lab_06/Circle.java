public class Circle extends Shape {

    private double radius;

    public Circle(double radius) {
        super("Koło");
        this.radius = radius;
        System.out.println("Konstruktor Circle");
    }

    @Override
    public double area() {
        return Math.PI * this.radius * this.radius;
    }
}