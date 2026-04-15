package models;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;

public class Withdraw {
    public static void withdraw(Account acc, double amount)
            throws InSufficientFundsException {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }
        if (amount > acc.getBalance()) {
            log(acc, "FAILED Withdrawal: " + amount);
            throw new InSufficientFundsException("Insufficient balance!!!");
        }
        double newBalance = acc.getBalance() - amount;
        acc.setBalance(newBalance);
        acc.addTransaction(-amount);
        log(acc, "Withdrawn: " + amount + " | Balance: " + newBalance);
        System.out.println("Withdrawn Amount: " + amount);
    }

    private static void log(Account acc, String msg) {
        try {
            new java.io.File("logs").mkdir();
            String fileName = "logs/" + acc.getAccountHolder() + ".log";
            FileWriter fw = new FileWriter(fileName, true);
            fw.write(LocalDateTime.now() + " - " + msg + "\n");
            fw.close();
        } catch (IOException e) {
            System.out.println("Log error");
        }
    }
}
