public class Ticket implements Printable {

    private String event;
    private String seat;

    public Ticket(String event, String seat) {
        this.event = event;
        this.seat = seat;
    }

    @Override
    public void print() {
        printHeader();
        System.out.printf("Bilet na: %s, miejsce: %s%n", this.event, this.seat);
    }
}