// Name: Boansi Prince Agyei
// Student ID: 22444954
// Question 1 - Encapsulation

public class WalletTest {

    public static void main(String[] args) {

        MoMoWallet wallet1 = new MoMoWallet("Ama Mensah", "0241234567", "1364");

        MoMoWallet wallet2 = new MoMoWallet("John Mensah", "0559876543", "5778");

        System.out.println("Valid deposit: " + wallet1.deposit(2500));
        System.out.println("Invalid deposit: " + wallet1.deposit(-50));

        System.out.println("Withdrawal: " + wallet1.withdraw(550, "1364"));

        System.out.println("Transfer: " + wallet1.transfer(wallet2, 300, "1364"));

        System.out.println("Wrong PIN: " + wallet1.withdraw(100, "1374"));
        System.out.println("More than the balance: " + wallet1.withdraw(3000, "1364"));
        System.out.println("TopUp: " + wallet1.deposit(10000));
        System.out.println("Daily Limit: " + wallet1.withdraw(4500, "1364"));
        System.out.println("PIN Change: " + wallet1.changePin("1364", "1111"));

        try {
            // create a MoMoWallet here with the phone number "123"
            MoMoWallet wallet3 = new MoMoWallet("Jonathan Smith", "123", "4578");
        } catch (IllegalArgumentException e) {
            System.out.println("Wrong Phone Number: " + e.getMessage());
        }

        System.out.println(wallet1);
        System.out.println(wallet2);

        System.out.println("Transactions: "
                + wallet1.getTransactionCount());

        System.out.println("Balance: GHS "
                + wallet1.getBalance());
    }
}
