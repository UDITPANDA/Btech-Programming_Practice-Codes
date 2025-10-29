// Program 3: Classes and Constructors
class Student {
    // Instance variables
    private String name;
    private int age;
    private String course;
    private double marks;
    
    // Default constructor (no parameters)
    public Student() {
        this.name = "Unknown";
        this.age = 0;
        this.course = "Not Assigned";
        this.marks = 0.0;
        System.out.println("Default constructor called");
    }
    
    // Parameterized constructor with 2 parameters
    public Student(String name, int age) {
        this.name = name;
        this.age = age;
        this.course = "Not Assigned";
        this.marks = 0.0;
        System.out.println("Parameterized constructor (2 params) called");
    }
    
    // Parameterized constructor with 4 parameters
    public Student(String name, int age, String course, double marks) {
        this.name = name;
        this.age = age;
        this.course = course;
        this.marks = marks;
        System.out.println("Parameterized constructor (4 params) called");
    }
    
    // Copy constructor
    public Student(Student other) {
        this.name = other.name;
        this.age = other.age;
        this.course = other.course;
        this.marks = other.marks;
        System.out.println("Copy constructor called");
    }
    
    // Method to display student information
    public void displayInfo() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Course: " + course);
        System.out.println("Marks: " + marks);
        System.out.println("------------------------");
    }
    
    // Getter methods
    public String getName() { return name; }
    public int getAge() { return age; }
    public String getCourse() { return course; }
    public double getMarks() { return marks; }
    
    // Setter methods
    public void setName(String name) { this.name = name; }
    public void setAge(int age) { this.age = age; }
    public void setCourse(String course) { this.course = course; }
    public void setMarks(double marks) { this.marks = marks; }
}

public class ConstructorDemo {
    public static void main(String[] args) {
        System.out.println("=== CONSTRUCTOR DEMONSTRATION ===\n");
        
        // Using default constructor
        System.out.println("1. Creating student with default constructor:");
        Student student1 = new Student();
        student1.displayInfo();
        
        // Using parameterized constructor with 2 parameters
        System.out.println("2. Creating student with parameterized constructor (2 params):");
        Student student2 = new Student("Alice Johnson", 20);
        student2.displayInfo();
        
        // Using parameterized constructor with 4 parameters
        System.out.println("3. Creating student with parameterized constructor (4 params):");
        Student student3 = new Student("Bob Smith", 22, "Computer Science", 85.5);
        student3.displayInfo();
        
        // Using copy constructor
        System.out.println("4. Creating student with copy constructor:");
        Student student4 = new Student(student3);
        student4.displayInfo();
        
        // Modifying student using setter methods
        System.out.println("5. Modifying student1 using setter methods:");
        student1.setName("Charlie Brown");
        student1.setAge(19);
        student1.setCourse("Mathematics");
        student1.setMarks(92.0);
        student1.displayInfo();
    }
}

// ================================================================

// Program 4: Classes, Methods, Objects and Method Overloading
class Calculator {
    // Method overloading - same method name with different parameters
    
    // Method to add two integers
    public int add(int a, int b) {
        System.out.println("Adding two integers: " + a + " + " + b);
        return a + b;
    }
    
    // Method to add three integers
    public int add(int a, int b, int c) {
        System.out.println("Adding three integers: " + a + " + " + b + " + " + c);
        return a + b + c;
    }
    
    // Method to add two double values
    public double add(double a, double b) {
        System.out.println("Adding two doubles: " + a + " + " + b);
        return a + b;
    }
    
    // Method to add two float values
    public float add(float a, float b) {
        System.out.println("Adding two floats: " + a + " + " + b);
        return a + b;
    }
    
    // Method to concatenate two strings (overloading with different data types)
    public String add(String a, String b) {
        System.out.println("Concatenating two strings: '" + a + "' + '" + b + "'");
        return a + b;
    }
    
    // Method overloading for multiplication
    public int multiply(int a, int b) {
        System.out.println("Multiplying two integers: " + a + " * " + b);
        return a * b;
    }
    
    public double multiply(double a, double b) {
        System.out.println("Multiplying two doubles: " + a + " * " + b);
        return a * b;
    }
    
    public int multiply(int a, int b, int c) {
        System.out.println("Multiplying three integers: " + a + " * " + b + " * " + c);
        return a * b * c;
    }
    
    // Method to display calculator info
    public void displayInfo() {
        System.out.println("This is a Calculator with overloaded methods");
        System.out.println("It can perform operations on different data types");
    }
}

class Shape {
    // Method overloading for area calculation
    
    // Area of square
    public double calculateArea(double side) {
        System.out.println("Calculating area of square with side: " + side);
        return side * side;
    }
    
    // Area of rectangle
    public double calculateArea(double length, double width) {
        System.out.println("Calculating area of rectangle with length: " + length + " and width: " + width);
        return length * width;
    }
    
    // Area of triangle
    public double calculateArea(double base, double height, String shapeType) {
        if (shapeType.equalsIgnoreCase("triangle")) {
            System.out.println("Calculating area of triangle with base: " + base + " and height: " + height);
            return 0.5 * base * height;
        }
        return 0;
    }
    
    // Area of circle
    public double calculateArea(double radius, boolean isCircle) {
        if (isCircle) {
            System.out.println("Calculating area of circle with radius: " + radius);
            return Math.PI * radius * radius;
        }
        return 0;
    }
}

public class MethodOverloadingDemo {
    public static void main(String[] args) {
        System.out.println("=== METHOD OVERLOADING DEMONSTRATION ===\n");
        
        // Creating Calculator object
        Calculator calc = new Calculator();
        calc.displayInfo();
        System.out.println();
        
        // Demonstrating method overloading with Calculator
        System.out.println("Calculator Method Overloading:");
        
        // Adding integers
        int result1 = calc.add(5, 3);
        System.out.println("Result: " + result1 + "\n");
        
        // Adding three integers
        int result2 = calc.add(5, 3, 2);
        System.out.println("Result: " + result2 + "\n");
        
        // Adding doubles
        double result3 = calc.add(5.5, 3.2);
        System.out.println("Result: " + result3 + "\n");
        
        // Adding floats
        float result4 = calc.add(2.5f, 1.5f);
        System.out.println("Result: " + result4 + "\n");
        
        // Adding strings
        String result5 = calc.add("Hello ", "World!");
        System.out.println("Result: " + result5 + "\n");
        
        // Multiplication overloading
        int result6 = calc.multiply(4, 5);
        System.out.println("Result: " + result6 + "\n");
        
        double result7 = calc.multiply(2.5, 3.0);
        System.out.println("Result: " + result7 + "\n");
        
        int result8 = calc.multiply(2, 3, 4);
        System.out.println("Result: " + result8 + "\n");
        
        // Creating Shape object
        System.out.println("Shape Area Calculation Method Overloading:");
        Shape shape = new Shape();
        
        // Calculate area of square
        double squareArea = shape.calculateArea(5.0);
        System.out.println("Square area: " + squareArea + "\n");
        
        // Calculate area of rectangle
        double rectangleArea = shape.calculateArea(6.0, 4.0);
        System.out.println("Rectangle area: " + rectangleArea + "\n");
        
        // Calculate area of triangle
        double triangleArea = shape.calculateArea(8.0, 6.0, "triangle");
        System.out.println("Triangle area: " + triangleArea + "\n");
        
        // Calculate area of circle
        double circleArea = shape.calculateArea(3.0, true);
        System.out.println("Circle area: " + circleArea + "\n");
        
        System.out.println("=== OBJECTS AND CLASSES SUMMARY ===");
        System.out.println("Created multiple objects: calc, shape");
        System.out.println("Demonstrated method overloading with different:");
        System.out.println("- Number of parameters");
        System.out.println("- Types of parameters");
        System.out.println("- Order of parameters");
    }
}