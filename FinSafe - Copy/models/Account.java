package models;

import java.io.*;
import java.util.ArrayList;

public class Account {
    private String accountHolder;
    private double balance;
    private ArrayList<Double> transactions;
    private String balanceFile;

    public Account(String accountHolder) {
        this.accountHolder = accountHolder;
        this.transactions = new ArrayList<>();
        this.balanceFile = "data/" + accountHolder + ".txt";
        createFileIfNotExist();
        this.balance = loadBalance();
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
        saveBalance();
    }

    public void addTransaction(double amount) {
        if (transactions.size() == 5) {
            transactions.remove(0);
        }
        transactions.add(amount);
    }

    public ArrayList<Double> getTransactions() {
        return transactions;
    }

    private void createFileIfNotExist() {
        try {
            new File("data").mkdir();
            File file = new File(balanceFile);
            if (!file.exists()) {
                FileWriter fw = new FileWriter(file);
                fw.write("0");
                fw.close();
            }
        } catch (IOException e) {
            System.out.println("File error");
        }
    }

    private double loadBalance() {
        try (BufferedReader br = new BufferedReader(new FileReader(balanceFile))) {
            return Double.parseDouble(br.readLine());
        } catch (Exception e) {
            return 0;
        }
    }

    private void saveBalance() {
        try (FileWriter fw = new FileWriter(balanceFile)) {
            fw.write(String.valueOf(balance));
        } catch (IOException e) {
            System.out.println("File Saveing error");
        }
    }
}