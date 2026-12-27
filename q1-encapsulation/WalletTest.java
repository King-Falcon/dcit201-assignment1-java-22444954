
public class WalletTest {

    public static void main(String[] args) {

        MoMoWallet wallet1 = new MoMoWallet("Ama Mensah", "0241234567", "1364");

        MoMoWallet wallet2 = new MoMoWallet("John Mensah", "0559876543", "5778");

        wallet1.deposit(2500);

        wallet1.withdraw(550, "1364");

        wallet1.transfer(wallet2, 300, "1364");

        System.out.println(wallet1);
        System.out.println(wallet2);

        System.out.println("Transactions: "
                + wallet1.getTransactionCount());

        System.out.println("Balance: GHS "
                + wallet1.getBalance());
    }
}
