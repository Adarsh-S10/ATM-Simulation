package app;

import java.util.Scanner;
import atm.*;
import user.User;

public class ATMApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Account account = new SavingsAccount("ACC123", 5000, 1234);
        User user = new User("Aditi", account);
        ATMService atmService = new ATMService(account);

        System.out.print("Enter PIN: ");
        int enteredPin = sc.nextInt();

        if (!account.validatePin(enteredPin)) {
            System.out.println("Invalid PIN. Access denied.");
            sc.close();
            return;
        }

        System.out.println("Welcome " + user.getName());

        while (true) {
            System.out.println("\n--- ATM Menu ---");
            System.out.println("1. Balance Inquiry");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Exit");
            System.out.print("Choose option: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    atmService.checkBalance();
                    break;

                case 2:
                    System.out.print("Enter amount to deposit: ");
                    atmService.deposit(sc.nextDouble());
                    break;

                case 3:
                    System.out.print("Enter amount to withdraw: ");
                    atmService.withdraw(sc.nextDouble());
                    break;

                case 4:
                    System.out.println("Thank you for using ATM.");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}
