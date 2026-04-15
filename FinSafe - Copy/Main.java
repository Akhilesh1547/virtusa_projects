import java.util.Scanner;
import models.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Account Holder Name: ");
        String name = sc.nextLine();
        Account acc = new Account(name);
        System.out.println("Welcome, " + name);

        while (true) {
            System.out.println("\n FinSafe Wallet : ");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. View Balance");
            System.out.println("4. Mini Statement");
            System.out.println("5. Exit");
            System.out.print("Choose option: ");
            int choice = sc.nextInt();
            try {
                switch (choice) {
                    case 1:
                        double d = sc.nextDouble();
                        Deposit.deposit(acc, d);
                        break;
                    case 2:
                        double w = sc.nextDouble();
                        Withdraw.withdraw(acc, w);
                        break;
                    case 3:
                        Balance.showBalance(acc);
                        break;
                    case 4:
                        Ministatement.showHistory(acc);
                        break;
                    case 5:
                        System.out.println("Thank You \nUse FinSafe Again!");
                        sc.close();
                        return;
                    default:
                        System.out.println("Invalid option!");
                }
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
