public class Invoice implements Printable {

    private String number;
    private double amount;

    public Invoice(String number, double amount) {
        this.number = number;
        this.amount = amount;
    }

    @Override
    public void print() {
        printHeader();
        System.out.printf("Faktura nr %s: %.2f zł%n", this.number, this.amount);
    }

    @Override
    public void printHeader() {
        System.out.println("=== FAKTURA ===");
    }
}