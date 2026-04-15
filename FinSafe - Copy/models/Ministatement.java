package models;

public class Ministatement {
    public static void showHistory(Account acc) {
        System.out.println("\n Last 5 Transactions");
        if (acc.getTransactions().isEmpty()) {
            System.out.println("No transactions yet.");
            return;
        }
        for (double t : acc.getTransactions()) {
            if (t > 0)
                System.out.println("Deposit: +" + t);
            else
                System.out.println("Withdraw: " + t);
        }
    }
}
