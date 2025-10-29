// Program 1: Hello World
public class HelloWorld {
    public static void main(String[] args) {
        System.out.println("Hello World!");
    }
}

// ================================================================

// Program 2: Data Types, Variables, Operators, Arrays and Control Structures
public class DataTypesAndStructures {
    public static void main(String[] args) {
        
        // ============ DATA TYPES AND VARIABLES ============
        System.out.println("=== DATA TYPES AND VARIABLES ===");
        
        // Primitive data types
        byte byteVar = 100;
        short shortVar = 1000;
        int intVar = 50000;
        long longVar = 100000L;
        float floatVar = 3.14f;
        double doubleVar = 3.14159;
        char charVar = 'A';
        boolean boolVar = true;
        
        // Reference data type
        String stringVar = "Hello Java";
        
        System.out.println("byte: " + byteVar);
        System.out.println("short: " + shortVar);
        System.out.println("int: " + intVar);
        System.out.println("long: " + longVar);
        System.out.println("float: " + floatVar);
        System.out.println("double: " + doubleVar);
        System.out.println("char: " + charVar);
        System.out.println("boolean: " + boolVar);
        System.out.println("String: " + stringVar);
        
        // ============ OPERATORS ============
        System.out.println("\n=== OPERATORS ===");
        
        int a = 10, b = 5;
        
        // Arithmetic operators
        System.out.println("Arithmetic Operators:");
        System.out.println("a + b = " + (a + b));
        System.out.println("a - b = " + (a - b));
        System.out.println("a * b = " + (a * b));
        System.out.println("a / b = " + (a / b));
        System.out.println("a % b = " + (a % b));
        
        // Relational operators
        System.out.println("\nRelational Operators:");
        System.out.println("a > b: " + (a > b));
        System.out.println("a < b: " + (a < b));
        System.out.println("a >= b: " + (a >= b));
        System.out.println("a <= b: " + (a <= b));
        System.out.println("a == b: " + (a == b));
        System.out.println("a != b: " + (a != b));
        
        // Logical operators
        System.out.println("\nLogical Operators:");
        boolean x = true, y = false;
        System.out.println("x && y: " + (x && y));
        System.out.println("x || y: " + (x || y));
        System.out.println("!x: " + (!x));
        
        // Assignment operators
        System.out.println("\nAssignment Operators:");
        int c = 20;
        System.out.println("c = " + c);
        c += 5; // c = c + 5
        System.out.println("c += 5: " + c);
        c -= 3; // c = c - 3
        System.out.println("c -= 3: " + c);
        c *= 2; // c = c * 2
        System.out.println("c *= 2: " + c);
        
        // ============ ARRAYS ============
        System.out.println("\n=== ARRAYS ===");
        
        // One-dimensional array
        int[] numbers = {10, 20, 30, 40, 50};
        System.out.println("One-dimensional array:");
        for (int i = 0; i < numbers.length; i++) {
            System.out.println("numbers[" + i + "] = " + numbers[i]);
        }
        
        // Two-dimensional array
        int[][] matrix = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        System.out.println("\nTwo-dimensional array:");
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }
        
        // ============ CONTROL STRUCTURES ============
        System.out.println("\n=== CONTROL STRUCTURES ===");
        
        // if-else statement
        System.out.println("If-else statement:");
        int num = 15;
        if (num > 10) {
            System.out.println(num + " is greater than 10");
        } else {
            System.out.println(num + " is not greater than 10");
        }
        
        // switch statement
        System.out.println("\nSwitch statement:");
        int day = 3;
        switch (day) {
            case 1:
                System.out.println("Monday");
                break;
            case 2:
                System.out.println("Tuesday");
                break;
            case 3:
                System.out.println("Wednesday");
                break;
            case 4:
                System.out.println("Thursday");
                break;
            case 5:
                System.out.println("Friday");
                break;
            default:
                System.out.println("Weekend");
        }
        
        // for loop
        System.out.println("\nFor loop:");
        for (int i = 1; i <= 5; i++) {
            System.out.println("Count: " + i);
        }
        
        // while loop
        System.out.println("\nWhile loop:");
        int count = 1;
        while (count <= 3) {
            System.out.println("While count: " + count);
            count++;
        }
        
        // do-while loop
        System.out.println("\nDo-while loop:");
        int doCount = 1;
        do {
            System.out.println("Do-while count: " + doCount);
            doCount++;
        } while (doCount <= 3);
        
        // Enhanced for loop (for-each)
        System.out.println("\nEnhanced for loop:");
        String[] fruits = {"Apple", "Banana", "Orange"};
        for (String fruit : fruits) {
            System.out.println("Fruit: " + fruit);
        }
        
        // Break and continue
        System.out.println("\nBreak and continue:");
        for (int i = 1; i <= 10; i++) {
            if (i == 5) {
                continue; // skip when i = 5
            }
            if (i == 8) {
                break; // exit loop when i = 8
            }
            System.out.println("Number: " + i);
        }
    }
}