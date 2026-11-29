public class ConsoleStorage implements Storage {

    @Override
    public void save(String data) {
        System.out.println("Wyświetlenie w konsoli: " + data);
    }
}