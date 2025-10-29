import java.util.Scanner;

public class Operator1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);  // Initialize Scanner

        char choice;
        do {
            System.out.print("Enter the number: ");
            int num = sc.nextInt();  // Take integer input

            System.out.println("Entered number: " + num);

            // Check even or odd using ternary operator
            System.out.println((num % 2 == 0) ? "Even" : "Odd");

            // Ask if the user wants to continue
            System.out.print("Do you want to enter another number? (y/n): ");
            choice = sc.next().charAt(0);  // Take first character of user input

        } while (choice == 'y' || choice == 'Y');  // Repeat if user types 'y' or 'Y'

        System.out.println("Program exited.");
        sc.close();  // Close Scanner
    }
d
}