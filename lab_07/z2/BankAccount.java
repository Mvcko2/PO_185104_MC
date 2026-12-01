package z2;

public class BankAccount {

    private String owner;
    private float balance;

    public BankAccount(String owner, float balance) {
        this.owner = owner;
        this.balance = balance;
    }

    public class Transaction{
        private String description;
        private  float amount;

        public Transaction(String description, float amount) {
            this.description = description;
            this.amount = amount;
        }

        public void print(){

            System.out.println(
                    "Właściciel: " + owner
                            + " | Opis: " + this.description
                            + " | Kwota: " + this.amount + " zł"
            );
        }

    }

}
