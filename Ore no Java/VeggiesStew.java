import java.util.Scanner;

class VeggiesStew {

    // Instance variables
    int Tomato;
	int Spinach;
    int Cilantro;
    boolean Carrot;

    // Static variable
    static int Potato;

    // Garnish indicator
    char Garnishes;

    // Method to input integer with validation
    int getValidIntInput(Scanner sc, String prompt) {
        int value;
        while (true) {
            System.out.print(prompt);
            if (sc.hasNextInt()) {
                value = sc.nextInt();
                break;
            } else {
                System.out.println("Invalid input! Please enter an integer value.");
                sc.next(); // consume the invalid input
            }
        }
        return value;
    }

    // Method to input boolean
    boolean getBooleanInput(Scanner sc, String prompt) {
        boolean value;
        while (true) {
            System.out.print(prompt);
            if (sc.hasNextBoolean()) {
                value = sc.nextBoolean();
                break;
            } else {
                System.out.println("Invalid input! Please enter 'true' or 'false'.");
                sc.next(); // consume invalid input
            }
        }
        return value;
    }

    // Method to calculate total cost
    int calculateCost() {
        return Tomato + Potato + Cilantro;
    }

    // Method to assign Garnishes based on Cilantro input
    void evaluateGarnish() {
        if (Cilantro > 0) {
            Garnishes = 'T'; // Tasty
        } else {
            Garnishes = 'P'; // Plain
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Object for handling inputs and displaying cost
        VeggiesStew Curry = new VeggiesStew();

        // Input values
        Potato = Curry.getValidIntInput(sc, "Enter quantity for Potato: ");
        Curry.Tomato = Curry.getValidIntInput(sc, "Enter quantity for Tomato: ");
        Curry.Spinach = Curry.getValidIntInput(sc, "Enter quantity for Spinach: ");
        Curry.Cilantro = Curry.getValidIntInput(sc, "Enter quantity for Cilantro: ");
        Curry.Carrot = Curry.getBooleanInput(sc, "Is Carrot added? (true/false): ");

        // Object for garnish taste
        VeggiesStew Taste = new VeggiesStew();
        Taste.Cilantro = Curry.Cilantro;
        Taste.evaluateGarnish();

        // Output values from Curry object
        System.out.println("\n--- Veggie Summary (Curry) ---");
        System.out.println("Potato: " + Potato);
        System.out.println("Tomato: " + Curry.Tomato);
		System.out.println("Spinach:"+Curry.Spinach);
        System.out.println("Cilantro: " + Curry.Cilantro);
        System.out.println("Carrot added: " + Curry.Carrot);
        System.out.println("Total Cost: " + Curry.calculateCost());

        // Output garnish taste from Taste object
        System.out.println("\n--- Garnish Check (Taste) ---");
        if (Taste.Garnishes == 'T') {
            System.out.println("Garnishes: T (Tasty)");
        } else {
            System.out.println("Garnishes: P (Plain)");
        }

        sc.close();
    }

}