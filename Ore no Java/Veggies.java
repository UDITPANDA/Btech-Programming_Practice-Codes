class Veggies {

    // Instance variables
    int Tomato = 25;
    int Cilantro = 80;
    boolean Carrot; // default value: false

    // Static variable
    static int Potato = 30;

    // Method demonstrating a local variable
    void Eat() {
        int Spinach = 40; // Local variable (only accessible within this method)
        System.out.println("Spinach (local variable): " + Spinach);
    }

    // Main method (entry point)
    public static void main(String[] args) {

        // Creating an object to access instance variables
        Veggies Curry = new Veggies();

        // Accessing static variable (no object needed)
        System.out.println("Potato (static variable): " + Potato);

        // Accessing instance variables
        System.out.println("Tomato (instance variable): " + Curry.Tomato);
        
        // Method call (prints local variable inside method)
        Curry.Eat();

        // Accessing another instance variable
        System.out.println("Cilantro (instance variable): " + Curry.Cilantro);

        // Default value of boolean instance variable
        System.out.println("Carrot (boolean instance variable, default): " + Curry.Carrot);
    }
}
