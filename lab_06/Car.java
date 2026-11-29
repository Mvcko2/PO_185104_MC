public class Car {

    private final Engine engine;
    private final Gearbox gearbox;

    public Car() {
        this.engine = new Engine();
        this.gearbox = new Gearbox();
    }

    public void start() {
        this.engine.start();
        this.gearbox.shiftGear(1);
        System.out.println("Samochód gotowy do jazdy.");
    }
}