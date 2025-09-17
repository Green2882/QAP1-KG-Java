
public class Account {

    // Set instance variables
    private String id;
    private String name;
    private int balance;

    // Parameterized constructors for accounts
    public Account(String id, String name) {

        this.id = id;
        this.name = name;
    }

    public Account(String id, String name, int balance) {

        this.id = id;
        this.name = name;
        this.balance = balance;
    }

    // Method to get account id
    public String getID() {

        return this.id;
    }

    // Method to get account name
    public String getName() {

        return this.name;
    }

    // Method to get account balance
    public int getBalance() {

        return this.balance;
    }

    // Method to add credit to account
    public int credit(int amount) {

        balance += amount;
        return balance;
    }

    // Method to make a debit purchase with account
    public int debit(int amount) {

        if (amount <= balance) {
            balance -= amount;
        } else {
            System.out.println("Amount exceeded balance");
        }

        return balance;
    }

    // Method to transfer from one account to another
    public int transferTo(Account another, int amount) {

        if (amount <= balance) {
            this.balance -= amount;
            another.balance += amount;
        } else {
            System.out.println("Amount exceeded balance");
        }
        return balance;
    }

    // Method for toString
    // From my understanding from qap instructions, we were not to call this in TestAccount.java, just getBalance
    public String toString() {

        return ("ID: " + this.getID() + ", Name: " + this.getName() + ", Balance: " + this.getBalance());
    }
}
