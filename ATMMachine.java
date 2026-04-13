import java.util.Scanner;

class ATM {
    // private float balance = 0;
    // private final int PIN = 1423;
    // private Scanner sc;
    float balance = 0;
    int PIN=1423;

    // public ATM() {
    //     sc = new Scanner(System.in);
    // }

    public void check_pin() {
        System.out.println("Enter your PIN: ");
        Scanner sc = new Scanner(System.in);
        int enteredPin = sc.nextInt();

        if (enteredPin == PIN) {
            menu();
        } else {
            System.out.println("Wrong PIN entered. Try again.\n");
        }
    }

    public void menu() {
        while (true) {
            System.out.println("\nSelect an option:");
            System.out.println("1. Check Balance");
            System.out.println("2. Withdraw Money");
            System.out.println("3. Deposit Money");
            System.out.println("4. Exit");
            System.out.println("Your choice: ");
            Scanner sc = new Scanner(System.in);
            
            int opt = sc.nextInt();

            switch (opt) {
                case 1:
                    check_balance();
                    break;
                case 2:
                    withdraw_money();
                    break;
                case 3:
                    deposit_amount();
                    break;
                case 4:
                    System.out.println("Exiting... Thank you!");
                    System.exit(0);
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    public void check_balance() {
        System.out.println("Current Balance: RS" + balance);
    }

    public void withdraw_money() {
        System.out.print("Enter the amount to withdraw: ");
        Scanner sc = new Scanner(System.in);
        float amount = sc.nextFloat();

        if (amount > balance) {
            System.out.println("Insufficient funds!");
        } else {
            balance -= amount;
            System.out.println("Withdrawal successful.");
        }
    }

    public void deposit_amount() {
        System.out.print("Enter the deposit amount: ");
        Scanner sc = new Scanner(System.in);
        float amount = sc.nextFloat();

        balance += amount;
        System.out.println("Deposit successful.");
    }
}

public class ATMMachine {
    public static void main(String[] args) {
        ATM atm = new ATM(); // here it is a formation of object...
        atm.check_pin();
    }
}
