public class TransferPayment implements PaymentMethod {

    @Override
    public void pay(double amount) {
        System.out.printf("Przelew: %.2f zł%n", amount);
    }
}