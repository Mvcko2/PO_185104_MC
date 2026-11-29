public class Eagle extends Bird implements Flyable {

    @Override
    public void eat() {
        System.out.println("Orzeł je mięso.");
    }

    @Override
    public void fly() {
        System.out.println("Orzeł lata.");
    }
}