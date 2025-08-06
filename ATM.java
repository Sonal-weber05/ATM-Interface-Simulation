import java.util.Scanner;

class ATM {
    private double balance;
    private final String correctPIN = "1234";

    public ATM() {
        this.balance = 1000.00; // Initial balance
    }

    // Authenticate user
    public boolean authenticate(String enteredPIN) {
        return correctPIN.equals(enteredPIN);
    }

    // Check current balance
    public void checkBalance() {
        System.out.println("Your current balance is: ₹" + balance);
    }

    // Deposit money
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("₹" + amount + " deposited successfully.");
            checkBalance();
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }

    // Withdraw money
    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount.");
        } else if (amount > balance) {
            System.out.println("Insufficient balance.");
        } else {
            balance -= amount;
            System.out.println("₹" + amount + " withdrawn successfully.");
            checkBalance();
        }
    }

    // Main menu
    public void showMenu() {
        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n==== ATM MENU ====");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    checkBalance();
                    break;
                case 2:
                    System.out.print("Enter amount to deposit: ₹");
                    double depositAmount = scanner.nextDouble();
                    deposit(depositAmount);
                    break;
                case 3:
                    System.out.print("Enter amount to withdraw: ₹");
                    double withdrawAmount = scanner.nextDouble();
                    withdraw(withdrawAmount);
                    break;
                case 4:
                    System.out.println("Thank you for using the ATM. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }

        } while (choice != 4);
    }

    // Entry point
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ATM atm = new ATM();

        System.out.println("==== Welcome to Java ATM ====");
        System.out.print("Please enter your 4-digit PIN: ");
        String inputPIN = scanner.nextLine();

        if (atm.authenticate(inputPIN)) {
            System.out.println("Authentication successful.");
            atm.showMenu();
        } else {
            System.out.println("Invalid PIN. Access denied.");
        }
    }
}
