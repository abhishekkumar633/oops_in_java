
    
import java.util.Scanner;

class BankAccount {
    private String depositorName;
    private String accountNo;
    private String accountType;
    private double balance;

    // Constructor to initialize account details
    public BankAccount(String depositorName, String accountNo, String accountType, double initialBalance) {
        this.depositorName = depositorName;
        this.accountNo = accountNo;
        this.accountType = accountType;
        this.balance = initialBalance;
    }

    // Method to deposit money
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposit successful. Current balance: $" + balance);
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }

    // Method to withdraw money after checking balance
    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawal successful. Remaining balance: $" + balance);
        } else if (amount > balance) {
            System.out.println("Insufficient balance!");
        } else {
            System.out.println("Invalid withdrawal amount.");
        }
    }

    // Method to display account holder's name and balance
    public void display() {
        System.out.println("\nAccount Holder: " + depositorName);
        System.out.println("Current Balance: $" + balance);
    }

}
 public class account{
 public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Getting account details from user
        System.out.print("Enter depositor name: ");
        String name = scanner.nextLine();
        System.out.print("Enter account number: ");
        String accNo = scanner.nextLine();
        System.out.print("Enter account type (Savings/Current): ");
        String accType = scanner.nextLine();
        System.out.print("Enter initial deposit amount: ");
        double initialBalance = scanner.nextDouble();

        // Creating a BankAccount object
        BankAccount myAccount = new BankAccount(name, accNo, accType, initialBalance);

        int choice;
        do {
            // Menu for user options
            System.out.println("\n--- BANK MENU ---");
            System.out.println("1. Deposit Money");
            System.out.println("2. Withdraw Money");
            System.out.println("3. Display Account Details");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt(); 

            switch (choice) {
                case 1:
                    System.out.print("Enter amount to deposit: ");
                    double depositAmount = scanner.nextDouble();
                    myAccount.deposit(depositAmount);
                    break;
                case 2:
                    System.out.print("Enter amount to withdraw: ");
                    double withdrawAmount = scanner.nextDouble();
                    myAccount.withdraw(withdrawAmount);
                    break;
                case 3:
                    myAccount.display();
                    break;
                case 4:
                    System.out.println("Exiting program. Thank you for using our bank!");
                    break;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        } while (choice != 4);

        scanner.close();
    }
 }
   


