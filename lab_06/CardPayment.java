public class CardPayment implements PaymentMethod {

    @Override
    public void pay(double amount) {
        System.out.printf("Płatność kartą: %.2f zł%n", amount);
    }
}