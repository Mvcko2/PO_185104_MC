public class Sparrow extends Bird implements Flyable {

    @Override
    public void eat() {
        System.out.println("Wróbel je nasiona.");
    }

    @Override
    public void fly() {
        System.out.println("Wróbel lata.");
    }
}