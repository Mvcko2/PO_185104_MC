public class BlikPayment extends Payment {
    @Override
    public void pay(double amount) {
        System.out.println("Płatnośc Blik: " + amount);
    }
}