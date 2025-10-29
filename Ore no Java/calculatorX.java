 
import java.util.Scanner;

public class calculatorX {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        
        // Getting two numbers for the calculation
        System.out.println("Enter two numbers:");
        int a = sc.nextInt();
        int b = sc.nextInt();
        
        // Getting the operation choice
        System.out.println("1 for Addition");
        System.out.println("2 for Subtraction");
        System.out.println("3 for Multiplication");
        System.out.println("4 for Division");
        
        System.out.println("Enter your choice (1-4):");
        int calculate = sc.nextInt(); // Corrected variable name
        
        int c = 0; // Variable for result
        
        switch(calculate) { // Using 'calculate' instead of 'month'
            case 1:
                c = a + b;
                System.out.println("Addition is: " + c);
                break;
            case 2:
                c = a - b;
                System.out.println("Subtraction is: " + c);
                break;
            case 3:
                c = a * b;
                System.out.println("Multiplication is: " + c);
                break;
            case 4:
                if (b != 0) {
                    c = a / b;
                    System.out.println("Division is: " + c);
                } else {
                    System.out.println("Error: Division by zero is not allowed.");
                }
                break;
            default:
                System.out.println("Invalid Input.");
        }
        
        sc.close(); // Closing the scanner
    }
}
/*import java.util.Scanner;
 
 public class calculatorX{//1
	public static void main(String[] args){//2
	
	Scanner sc=new Scanner(System.in);
	int a = sc.nextInt();
	int b = sc.nextInt();
	int c;
	int claculate = sc.nextInt();;
	
	System.out.println("1 for Addition");
	System.out.println("2 for Subtraction");
	System.out.println("3 for multiplicaltion");
	System.out.println("4 for division");
	
	System.out.println("Enter your choice(1-4):"+calculate);
	
	System.out.println("Enter the numbers:"+(a,b));
	
	switch(month){//beta
			case 1:
			c=a+b;
			System.out.println("Addition is="+c);
			break;
			case 2:
			c=a-b;
			System.out.println("Subtraction is="+c);
			break;
			case 3:
			System.out.println("Multipliplication is="+c);
			break;
			case 4:
			System.out.println("Division is="+c);
			break;
		default:
			System.out.println("Invalid Input.");
		}
	
	
	}
	
	sc.close();
	
	
	}*/