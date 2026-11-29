public class Rectangle extends Shape {

    private double width;
    private double height;

    public Rectangle(double width, double height) {
        super("Prostokąt");
        this.width = width;
        this.height = height;
        System.out.println("Konstruktor Rectangle");
    }

    @Override
    public double area() {
        return this.width * this.height;
    }
}