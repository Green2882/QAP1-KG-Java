
public class TestAccount {

    public static void main(String[] args) {

        // Create two accounts
        Account Acc1 = new Account("Acc1", "Chequing", 5000);
        Account Acc2 = new Account("Acc2", "Savings", 4000);

        // Print balance of both accounts
        System.out.println(Acc1.getID() + " balance: " + Acc1.getBalance());
        System.out.println(Acc2.getID() + " balance: " + Acc2.getBalance());

        // Transfer from Acc1 to Acc2
        Acc1.transferTo(Acc2, 1000);

        // Print balance of both accounts after transfer
        System.out.println();
        System.out.println(Acc1.getID() + " balance after transfer: " + Acc1.getBalance());
        System.out.println(Acc2.getID() + " balance after transfer: " + Acc2.getBalance());

    }
}
