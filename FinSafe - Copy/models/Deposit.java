package models;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;

public class Deposit {
    public static void deposit(Account acc, double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }
        double newBalance = acc.getBalance() + amount;
        acc.setBalance(newBalance);
        acc.addTransaction(amount);
        log(acc, "Deposited: " + amount + " | Balance: " + newBalance);
        System.out.println("Deposited Amount: " + amount);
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
