import java.util.InputMismatchException;
import java.util.Scanner;

public class ATM {

    private static double balance = 10000.0; 
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        displayWelcome();

        while (true) {
            displayMenu();
            int choice = getUserChoice();

            switch (choice) {
                case 1:
                    checkBalance();
                    break;
                case 2:
                    deposit();
                    break;
                case 3:
                    withdraw();
                    break;
                case 4:
                    exitATM();
                    return; 
                default:
                    System.out.println("Invalid option. Please choose a number from 1 to 4.");
                    break;
            }
            System.out.println(); 
        }
    }

    

    private static void displayWelcome() {
        System.out.println("--- Welcome to the EasyBank ATM! ---");
    }

    private static void displayMenu() {
        System.out.println("Please select an option:");
        System.out.println("1. Check Balance");
        System.out.println("2. Deposit Funds");
        System.out.println("3. Withdraw Cash");
        System.out.println("4. Exit");
        System.out.print("Enter your choice: ");
    }

    private static int getUserChoice() {
        try {
            return scanner.nextInt();
        } catch (InputMismatchException e) {
            System.out.println("Invalid input. Please enter a number.");
            scanner.next(); 
            return -1; 
        }
    }

    private static void checkBalance() {
        System.out.printf("Your current balance is: %.2f Rs.\n", balance);
    }

    private static void deposit() {
        System.out.print("Enter deposit amount: ");
        double amount = getValidAmount();

        if (amount > 0) {
            balance += amount;
            System.out.printf("Successfully deposited %.2f Rs. Your new balance is: %.2f Rs.\n", amount, balance);
        } else if (amount != -1) { 
            System.out.println("Deposit amount must be positive.");
        }
    }

    private static void withdraw() {
        System.out.print("Enter withdrawal amount: ");
        double amount = getValidAmount();

        if (amount > 0) {
            if (amount <= balance) {
                balance -= amount;
                System.out.printf("Successfully withdrew %.2f Rs. Your new balance is: %.2f Rs.\n", amount, balance);
            } else {
                System.out.println("Withdrawal failed: Insufficient funds.");
            }
        } else if (amount != -1) {
            System.out.println("Withdrawal amount must be positive.");
        }
    }

    private static double getValidAmount() {
        try {
            double amount = scanner.nextDouble();
            if (amount < 0) {
                System.out.println("Amount cannot be negative. Please enter a positive value.");
                return -1; 
            }
            return amount;
        } catch (InputMismatchException e) {
            System.out.println("Invalid input. Please enter a numeric amount.");
            scanner.next(); 
            return -1; 
        }
    }

    private static void exitATM() {
        System.out.println("Thank you for choosing EasyBank ATM. Have a great day!");
        scanner.close(); 
    }
}