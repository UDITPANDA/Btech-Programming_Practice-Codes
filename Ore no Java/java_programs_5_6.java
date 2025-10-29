// Program 5: Inheritance and Method Overriding

// Base class (Parent class)
class Animal {
    protected String name;
    protected int age;
    protected String species;
    
    // Constructor
    public Animal(String name, int age, String species) {
        this.name = name;
        this.age = age;
        this.species = species;
        System.out.println("Animal constructor called");
    }
    
    // Method that will be overridden
    public void makeSound() {
        System.out.println(name + " makes a generic animal sound");
    }
    
    // Method that will be overridden
    public void move() {
        System.out.println(name + " moves in some way");
    }
    
    // Method that won't be overridden
    public void eat() {
        System.out.println(name + " is eating");
    }
    
    // Method to display basic info
    public void displayInfo() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age + " years");
        System.out.println("Species: " + species);
    }
}

// Derived class 1 (Child class)
class Dog extends Animal {
    private String breed;
    
    // Constructor
    public Dog(String name, int age, String breed) {
        super(name, age, "Canine"); // Call parent constructor
        this.breed = breed;
        System.out.println("Dog constructor called");
    }
    
    // Method overriding - providing specific implementation
    @Override
    public void makeSound() {
        System.out.println(name + " barks: Woof! Woof!");
    }
    
    @Override
    public void move() {
        System.out.println(name + " runs on four legs");
    }
    
    // Dog-specific method
    public void wagTail() {
        System.out.println(name + " is wagging its tail happily");
    }
    
    // Overriding displayInfo to include breed
    @Override
    public void displayInfo() {
        super.displayInfo(); // Call parent method
        System.out.println("Breed: " + breed);
    }
}

// Derived class 2 (Child class)
class Cat extends Animal {
    private boolean isIndoor;
    
    // Constructor
    public Cat(String name, int age, boolean isIndoor) {
        super(name, age, "Feline"); // Call parent constructor
        this.isIndoor = isIndoor;
        System.out.println("Cat constructor called");
    }
    
    // Method overriding
    @Override
    public void makeSound() {
        System.out.println(name + " meows: Meow! Meow!");
    }
    
    @Override
    public void move() {
        System.out.println(name + " gracefully walks and can climb");
    }
    
    // Cat-specific method
    public void purr() {
        System.out.println(name + " is purring contentedly");
    }
    
    // Overriding displayInfo
    @Override
    public void displayInfo() {
        super.displayInfo(); // Call parent method
        System.out.println("Indoor cat: " + (isIndoor ? "Yes" : "No"));
    }
}

// Derived class 3 (Child class)
class Bird extends Animal {
    private boolean canFly;
    
    // Constructor
    public Bird(String name, int age, boolean canFly) {
        super(name, age, "Avian"); // Call parent constructor
        this.canFly = canFly;
        System.out.println("Bird constructor called");
    }
    
    // Method overriding
    @Override
    public void makeSound() {
        System.out.println(name + " chirps: Tweet! Tweet!");
    }
    
    @Override
    public void move() {
        if (canFly) {
            System.out.println(name + " flies through the air");
        } else {
            System.out.println(name + " walks and hops on the ground");
        }
    }
    
    // Bird-specific method
    public void buildNest() {
        System.out.println(name + " is building a nest");
    }
    
    // Overriding displayInfo
    @Override
    public void displayInfo() {
        super.displayInfo(); // Call parent method
        System.out.println("Can fly: " + (canFly ? "Yes" : "No"));
    }
}

public class InheritanceDemo {
    public static void main(String[] args) {
        System.out.println("=== INHERITANCE AND METHOD OVERRIDING DEMONSTRATION ===\n");
        
        // Creating objects of different classes
        System.out.println("1. Creating Animal object:");
        Animal genericAnimal = new Animal("Generic", 5, "Unknown");
        genericAnimal.displayInfo();
        genericAnimal.makeSound();
        genericAnimal.move();
        genericAnimal.eat();
        System.out.println();
        
        System.out.println("2. Creating Dog object:");
        Dog myDog = new Dog("Buddy", 3, "Golden Retriever");
        myDog.displayInfo();
        myDog.makeSound(); // Overridden method
        myDog.move(); // Overridden method
        myDog.eat(); // Inherited method
        myDog.wagTail(); // Dog-specific method
        System.out.println();
        
        System.out.println("3. Creating Cat object:");
        Cat myCat = new Cat("Whiskers", 2, true);
        myCat.displayInfo();
        myCat.makeSound(); // Overridden method
        myCat.move(); // Overridden method
        myCat.eat(); // Inherited method
        myCat.purr(); // Cat-specific method
        System.out.println();
        
        System.out.println("4. Creating Bird object:");
        Bird myBird = new Bird("Tweety", 1, true);
        myBird.displayInfo();
        myBird.makeSound(); // Overridden method
        myBird.move(); // Overridden method
        myBird.eat(); // Inherited method
        myBird.buildNest(); // Bird-specific method
        System.out.println();
        
        // Demonstrating polymorphism
        System.out.println("5. Polymorphism demonstration:");
        Animal[] animals = {
            new Dog("Max", 4, "Labrador"),
            new Cat("Luna", 3, false),
            new Bird("Robin", 2, true)
        };
        
        for (Animal animal : animals) {
            System.out.println("--- " + animal.name + " ---");
            animal.makeSound(); // Calls overridden method based on actual object type
            animal.move(); // Calls overridden method based on actual object type
            System.out.println();
        }
    }
}

// ================================================================

// Program 6: Package Demonstration

// First, let's create the package structure and classes
// Note: In a real project, these would be in separate files in appropriate directories

// Package: com.university.student
/*
File structure would be:
src/
  com/
    university/
      student/
        Student.java
        Course.java
      faculty/
        Professor.java
      utils/
        Calculator.java
*/

// Student.java (in package com.university.student)
package com.university.student;

public class Student {
    private String studentId;
    private String name;
    private String department;
    
    public Student(String studentId, String name, String department) {
        this.studentId = studentId;
        this.name = name;
        this.department = department;
    }
    
    public void displayStudentInfo() {
        System.out.println("Student ID: " + studentId);
        System.out.println("Name: " + name);
        System.out.println("Department: " + department);
    }
    
    // Getters
    public String getStudentId() { return studentId; }
    public String getName() { return name; }
    public String getDepartment() { return department; }
}

// Course.java (in package com.university.student)
package com.university.student;

public class Course {
    private String courseId;
    private String courseName;
    private int credits;
    
    public Course(String courseId, String courseName, int credits) {
        this.courseId = courseId;
        this.courseName = courseName;
        this.credits = credits;
    }
    
    public void displayCourseInfo() {
        System.out.println("Course ID: " + courseId);
        System.out.println("Course Name: " + courseName);
        System.out.println("Credits: " + credits);
    }
    
    // Getters
    public String getCourseId() { return courseId; }
    public String getCourseName() { return courseName; }
    public int getCredits() { return credits; }
}

// Professor.java (in package com.university.faculty)
package com.university.faculty;

public class Professor {
    private String professorId;
    private String name;
    private String department;
    private String specialization;
    
    public Professor(String professorId, String name, String department, String specialization) {
        this.professorId = professorId;
        this.name = name;
        this.department = department;
        this.specialization = specialization;
    }
    
    public void displayProfessorInfo() {
        System.out.println("Professor ID: " + professorId);
        System.out.println("Name: " + name);
        System.out.println("Department: " + department);
        System.out.println("Specialization: " + specialization);
    }
    
    // Getters
    public String getProfessorId() { return professorId; }
    public String getName() { return name; }
    public String getDepartment() { return department; }
    public String getSpecialization() { return specialization; }
}

// MathUtils.java (in package com.university.utils)
package com.university.utils;

public class MathUtils {
    
    // Static methods for mathematical operations
    public static double calculateGPA(double[] grades) {
        if (grades.length == 0) return 0.0;
        
        double sum = 0;
        for (double grade : grades) {
            sum += grade;
        }
        return sum / grades.length;
    }
    
    public static double calculatePercentage(double obtained, double total) {
        if (total == 0) return 0.0;
        return (obtained / total) * 100;
    }
    
    public static String getGrade(double percentage) {
        if (percentage >= 90) return "A+";
        else if (percentage >= 80) return "A";
        else if (percentage >= 70) return "B";
        else if (percentage >= 60) return "C";
        else if (percentage >= 50) return "D";
        else return "F";
    }
    
    public static void displayCalculatorInfo() {
        System.out.println("University Math Utils Package");
        System.out.println("Provides utility methods for academic calculations");
    }
}

// StringUtils.java (in package com.university.utils)
package com.university.utils;

public class StringUtils {
    
    public static String formatStudentId(String id) {
        return "STU-" + id.toUpperCase();
    }
    
    public static String formatProfessorId(String id) {
        return "PROF-" + id.toUpperCase();
    }
    
    public static String capitalizeWords(String input) {
        if (input == null || input.isEmpty()) return input;
        
        String[] words = input.split(" ");
        StringBuilder result = new StringBuilder();
        
        for (String word : words) {
            if (word.length() > 0) {
                result.append(Character.toUpperCase(word.charAt(0)));
                if (word.length() > 1) {
                    result.append(word.substring(1).toLowerCase());
                }
                result.append(" ");
            }
        }
        
        return result.toString().trim();
    }
}

// Main class to demonstrate packages
// PackageDemo.java (default package or main package)
import com.university.student.Student;
import com.university.student.Course;
import com.university.faculty.Professor;
import com.university.utils.MathUtils;
import com.university.utils.StringUtils;

public class PackageDemo {
    public static void main(String[] args) {
        System.out.println("=== PACKAGE DEMONSTRATION ===\n");
        
        // Using classes from com.university.student package
        System.out.println("1. Using Student package:");
        Student student1 = new Student("12345", "john doe", "Computer Science");
        
        // Using StringUtils to format the name
        String formattedName = StringUtils.capitalizeWords(student1.getName());
        String formattedId = StringUtils.formatStudentId(student1.getStudentId());
        
        System.out.println("Original Student Info:");
        student1.displayStudentInfo();
        System.out.println("Formatted Name: " + formattedName);
        System.out.println("Formatted ID: " + formattedId);
        System.out.println();
        
        // Using Course class
        System.out.println("2. Using Course from student package:");
        Course course1 = new Course("CS101", "Introduction to Programming", 3);
        Course course2 = new Course("CS201", "Data Structures", 4);
        course1.displayCourseInfo();
        System.out.println();
        course2.displayCourseInfo();
        System.out.println();
        
        // Using classes from com.university.faculty package
        System.out.println("3. Using Professor from faculty package:");
        Professor prof1 = new Professor("prof001", "dr. jane smith", "Computer Science", "Artificial Intelligence");
        
        String formattedProfName = StringUtils.capitalizeWords(prof1.getName());
        String formattedProfId = StringUtils.formatProfessorId(prof1.getProfessorId());
        
        System.out.println("Original Professor Info:");
        prof1.displayProfessorInfo();
        System.out.println("Formatted Name: " + formattedProfName);
        System.out.println("Formatted ID: " + formattedProfId);
        System.out.println();
        
        // Using classes from com.university.utils package
        System.out.println("4. Using MathUtils from utils package:");
        MathUtils.displayCalculatorInfo();
        
        // Calculate GPA
        double[] grades = {85.5, 92.0, 78.5, 88.0, 90.5};
        double gpa = MathUtils.calculateGPA(grades);
        System.out.println("Student grades: ");
        for (int i = 0; i < grades.length; i++) {
            System.out.println("Subject " + (i + 1) + ": " + grades[i]);
        }
        System.out.println("Calculated GPA: " + String.format("%.2f", gpa));
        
        // Calculate percentage and grade
        double percentage = MathUtils.calculatePercentage(427.5, 500); // Total of grades out of 500
        String letterGrade = MathUtils.getGrade(percentage);
        System.out.println("Percentage: " + String.format("%.2f", percentage) + "%");
        System.out.println("Letter Grade: " + letterGrade);
        System.out.println();
        
        System.out.println("5. Package Benefits Demonstrated:");
        System.out.println("- Code organization: Related classes grouped together");
        System.out.println("- Namespace management: Avoiding naming conflicts");
        System.out.println("- Access control: Package-private access");
        System.out.println("- Reusability: Utils package can be used across projects");
        System.out.println("- Maintainability: Easy to locate and modify related code");
        
        System.out.println("\n6. Import statements used:");
        System.out.println("- import com.university.student.Student;");
        System.out.println("- import com.university.student.Course;");
        System.out.println("- import com.university.faculty.Professor;");
        System.out.println("- import com.university.utils.MathUtils;");
        System.out.println("- import com.university.utils.StringUtils;");
    }
}