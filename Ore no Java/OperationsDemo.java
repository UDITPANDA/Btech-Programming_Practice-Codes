public class OperationsDemo {

    public static void main(String[] args) {
        // Arithmetic Operations
        int a = 10, b = 3;
        System.out.println("Arithmetic Operations:");
        System.out.println("a + b = " + (a + b));
        System.out.println("a - b = " + (a - b));
        System.out.println("a * b = " + (a * b));
        System.out.println("a / b = " + (a / b));
        System.out.println("a % b = " + (a % b));

        // Logical Operations
        boolean x = true, y = false;
        System.out.println("\nLogical Operations:");
        System.out.println("x && y = " + (x && y));
        System.out.println("x || y = " + (x || y));
        System.out.println("!x = " + (!x));

        // Relational Operations
        System.out.println("\nRelational Operations:");
        System.out.println("a == b: " + (a == b));
        System.out.println("a != b: " + (a != b));
        System.out.println("a > b: " + (a > b));
        System.out.println("a < b: " + (a < b));
        System.out.println("a >= b: " + (a >= b));
        System.out.println("a <= b: " + (a <= b));

        // Bitwise Operations
        System.out.println("\nBitwise Operations:");
        System.out.println("a & b = " + (a & b));
        System.out.println("a | b = " + (a | b));
        System.out.println("a ^ b = " + (a ^ b));
        System.out.println("~a = " + (~a));
        System.out.println("a << 1 = " + (a << 1));
        System.out.println("a >> 1 = " + (a >> 1));

        // String Operations
        String str1 = "Hello";
        String str2 = "World";
        System.out.println("\nString Operations:");
        System.out.println("Concatenation: " + str1 + " " + str2);
        System.out.println("Equals: " + str1.equals(str2));
        System.out.println("Equals Ignore Case: " + str1.equalsIgnoreCase("hello"));
        System.out.println("Contains 'lo': " + str1.contains("lo"));
        System.out.println("Length of str1: " + str1.length());
        System.out.println("Char at index 1: " + str1.charAt(1));
        System.out.println("Substring (1, 4): " + str1.substring(1, 4));
        System.out.println("To Upper Case: " + str1.toUpperCase());
        System.out.println("To Lower Case: " + str1.toLowerCase());
    }
}