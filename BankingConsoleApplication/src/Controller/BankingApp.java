package Controller;

import java.util.Scanner;

public class BankingApp {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        double balance = 0.0;
        boolean running = true;

        System.out.println("Welcome to Simple Bank");

        while (running) {
            showMenu();

            int choice = getIntInput("Enter your choice: ");

            switch (choice) {
                case 1:
                    double depAmount = getPositiveAmount("Enter amount to deposit: ");
                    balance += depAmount;
                    System.out.println("Deposited: " + depAmount);
                    System.out.println("Current Balance: " + balance);
                    break;

                case 2:
                    double wdAmount = getPositiveAmount("Enter amount to withdraw: ");
                    try {
                        balance = withdraw(balance, wdAmount);
                        System.out.println("Withdrawn: " + wdAmount);
                        System.out.println("Current Balance: " + balance);
                    } catch (InsufficientFundsException e) {
                        System.out.println("Withdraw failed: " + e.getMessage());
                    }
                    break;

                case 3:
                    System.out.println("Current Balance: " + balance);
                    break;

                case 4:
                    System.out.println("Thank you for using Simple Bank.");
                    running = false;
                    break;

                default:
                    System.out.println("Invalid choice. Please enter 1, 2, 3, or 4.");
            }

            System.out.println();
        }

        sc.close();
    }

    static void showMenu() {
        System.out.println("---------------------------");
        System.out.println("1. Deposit");
        System.out.println("2. Withdraw");
        System.out.println("3. Check Balance");
        System.out.println("4. Exit");
        System.out.println("---------------------------");
    }

    static int getIntInput(String message) {
        while (true) {
            try {
                System.out.print(message);
                String line = sc.nextLine();
                int value = Integer.parseInt(line);
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Enter a valid number.");
            }
        }
    }

    static double getPositiveAmount(String message) {
        while (true) {
            try {
                System.out.print(message);
                String line = sc.nextLine();
                double amount = Double.parseDouble(line);

                if (amount <= 0) {
                    throw new IllegalArgumentException("Amount must be greater than 0.");
                }

                return amount;
            } catch (NumberFormatException e) {
                System.out.println("Enter a valid number.");
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    static double withdraw(double balance, double amount) throws InsufficientFundsException {
        if (amount > balance) {
            throw new InsufficientFundsException(
                "Not enough balance. Balance: " + balance + ", Withdraw: " + amount
            );
        }
        return balance - amount;
    }
}

class InsufficientFundsException extends Exception {
    public InsufficientFundsException(String message) {
        super(message);
    }
}