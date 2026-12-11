package Lab_19To21;

public class Main {

    public static void main(String[] args) {

        BankAccount account = new BankAccount();

        BankTransaction t1 =
            new BankTransaction(account, 700, "deposit");

        BankTransaction t2 =
            new BankTransaction(account, 450, "withdraw");

        BankTransaction t3 =
            new BankTransaction(account, 250, "withdraw");

        // Setting thread names
        t1.setName("Deposit Worker");
        t2.setName("Cashier A");
        t3.setName("Cashier B");

        // Setting thread priorities
        t1.setPriority(3);
        t2.setPriority(5);
        t3.setPriority(8);

        // Displaying thread names and priorities
        System.out.println("=== Thread Details ===");

        System.out.println(t1.getName() + " Priority: " + t1.getPriority());
        System.out.println(t2.getName() + " Priority: " + t2.getPriority());
        System.out.println(t3.getName() + " Priority: " + t3.getPriority());

        System.out.println("\n=== Banking Transactions ===");

        // Starting threads
        t1.start();
        t2.start();
        t3.start();

        try {
            t1.join();
            t2.join();
            t3.join();
        } catch (InterruptedException e) {
            System.out.println(e);
        }

        System.out.println("\nFinal Balance: " + account.balance);
    }
}
