import java.util.Scanner; // Import Scanner for user input

public class Main2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Create Scanner object
        
        System.out.print("Enter first number: ");
        int num1 = scanner.nextInt(); // Read first number
        
        System.out.print("Enter second number: ");
        int num2 = scanner.nextInt(); // Read second number
        
        int sum = num1 + num2; // Perform addition
        
        System.out.println("The sum is: " + sum); // Print the result
        
        scanner.close(); // Close the scanner
    }
}
