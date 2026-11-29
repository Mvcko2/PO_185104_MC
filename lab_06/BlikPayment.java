public class BlikPayment implements PaymentMethod {

    @Override
    public void pay(double amount) {
        System.out.printf("Płatność BLIK: %.2f zł%n", amount);
    }
}