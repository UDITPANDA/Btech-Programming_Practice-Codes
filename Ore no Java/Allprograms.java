/*Some program prractice Question
Set-1
1.	Multiply Two Floating-Point Numbers
2.	Swap Two Numbers
3.	Check Even or Odd Integers
4.	Find Largest Among 3 Numbers
5.	Find LCM of 2 numbers
6.	Find GCD or HCF of 2 numbers
7.	Display All Prime Numbers from 1 to N
8.	Check Leap Year
9.	Check Armstrong Number between Two Integers
10.	Check whether the input number is a Neon Number
11.	Check whether input character is vowel or consonant
12.	Find Factorial of a number
13.	Find Even Sum of Fibonacci Series Till number N
14.	Calculate Simple Interest
15.	Calculate Compound Interest 
16.	Find the Perimeter of a Rectangle
17.	: Sum of even numbers in a range
18.	Check if a number is a valid Palindrome
19.	: Sum of digits of a number
20.	: Sum of even digits in a number
21.	Sum of odd digits in a number
22.	Sum of prime digits in a number
23.	Count number of digits in a number


*/
import java.util.Scanner;

public class Allprograms {
    
    // 1. Multiply Two Floating-Point Numbers
    // Algorithm: Read two float numbers, multiply them, display result
    public static void multiplyFloats() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first float: ");
        float num1 = sc.nextFloat();
        System.out.print("Enter second float: ");
        float num2 = sc.nextFloat();
        float result = num1 * num2;
        System.out.println("Product: " + result);
    }
    
    // 2. Swap Two Numbers
    // Algorithm: Use temporary variable to exchange values
    public static void swapNumbers() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first number: ");
        int a = sc.nextInt();
        System.out.print("Enter second number: ");
        int b = sc.nextInt();
        
        System.out.println("Before swap: a=" + a + ", b=" + b);
        int temp = a;
        a = b;
        b = temp;
        System.out.println("After swap: a=" + a + ", b=" + b);
    }
    
    // 3. Check Even or Odd
    // Algorithm: If number % 2 == 0, it's even, else odd
    public static void checkEvenOdd() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        
        if (num % 2 == 0) {
            System.out.println(num + " is Even");
        } else {
            System.out.println(num + " is Odd");
        }
    }
    
    // 4. Find Largest Among 3 Numbers
    // Algorithm: Compare each number with others using if-else
    public static void findLargest() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter three numbers: ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        
        int largest = a;
        if (b > largest) largest = b;
        if (c > largest) largest = c;
        
        System.out.println("Largest number is: " + largest);
    }
    
    // 5. Find LCM of 2 numbers
    // Algorithm: LCM = (a * b) / GCD(a, b)
    public static void findLCM() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter two numbers: ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        
        int gcd = findGCD(a, b);
        int lcm = (a * b) / gcd;
        System.out.println("LCM of " + a + " and " + b + " is: " + lcm);
    }
    
    // 6. Find GCD using Euclidean algorithm
    // Algorithm: Keep dividing larger by smaller until remainder is 0
    public static int findGCD(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }
    
    // 7. Display All Prime Numbers from 1 to N
    // Algorithm: For each number, check if it has any divisor other than 1 and itself
    public static void displayPrimes() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter N: ");
        int n = sc.nextInt();
        
        System.out.print("Prime numbers from 1 to " + n + ": ");
        for (int i = 2; i <= n; i++) {
            if (isPrime(i)) {
                System.out.print(i + " ");
            }
        }
        System.out.println();
    }
    
    public static boolean isPrime(int num) {
        if (num < 2) return false;
        for (int i = 2; i <= Math.sqrt(num); i++) {
            if (num % i == 0) return false;
        }
        return true;
    }
    
    // 8. Check Leap Year
    // Algorithm: Divisible by 4, but if divisible by 100, must also be divisible by 400
    public static void checkLeapYear() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter year: ");
        int year = sc.nextInt();
        
        boolean isLeap = (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
        
        if (isLeap) {
            System.out.println(year + " is a leap year");
        } else {
            System.out.println(year + " is not a leap year");
        }
    }
    
    // 9. Check Armstrong Number
    // Algorithm: Sum of cubes of digits equals the original number
    public static void checkArmstrong() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        
        int original = num;//for original value comparation
        int sum = 0;
		int temp = num;// for while loop reference
		int digits=0;
		while(temp>0){
			digits++;
			temp/=10;
		}
        
        while (num > 0) {
            int digit =  num%10;
            sum += Math.pow(digit, digits);// works as (digit of num)^(number of digits in the num).
            num /= 10;
        }
        
        if (sum == original) {
            System.out.println(original + " is an Armstrong number");
        } else {
            System.out.println(original + " is not an Armstrong number");
        }
    }
    
    // 10. Check Neon Number
    // Algorithm: Square of number's sum of digits equals the original number
    public static void checkNeon() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        
        int square = num * num;
        int sum = 0;
        
        while (square > 0) {
            sum += square % 10;
            square /= 10;
        }
        
        if (sum == num) {
            System.out.println(num + " is a Neon number");
        } else {
            System.out.println(num + " is not a Neon number");
        }
    }
    
    // 11. Check Vowel or Consonant
    // Algorithm: Check if character matches any vowel (a, e, i, o, u)
    public static void checkVowelConsonant() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a character: ");
        char ch = sc.next().toLowerCase().charAt(0);
        
        if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
            System.out.println(ch + " is a vowel");
        } else if (ch >= 'a' && ch <= 'z') {
            System.out.println(ch + " is a consonant");
        } else {
            System.out.println("Not a valid alphabet");
        }
    }
    
    // 12. Find Factorial
    // Algorithm: Multiply all numbers from 1 to n
    public static void findFactorial() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        
        long factorial = 1;
        for (int i = 1; i <= n; i++) {
            factorial *= i;
        }
        
        System.out.println("Factorial of " + n + " is: " + factorial);
    }
    
    // 13. Even Sum of Fibonacci Series Till N
    // Algorithm: Generate Fibonacci, add even numbers
    public static void fibonacciEvenSum() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter N: ");
        int n = sc.nextInt();
        
        int a = 0, b = 1, sum = 0;
        
        while (a <= n) {
            if (a % 2 == 0) {
                sum += a;
            }
            int temp = a + b;
            a = b;
            b = temp;
        }
        
        System.out.println("Sum of even Fibonacci numbers up to " + n + ": " + sum);
    }
    
    // 14. Calculate Simple Interest
    // Algorithm: SI = (Principal * Rate * Time) / 100
    public static void simpleInterest() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Principal, Rate, Time: ");
        double p = sc.nextDouble();
        double r = sc.nextDouble();
        double t = sc.nextDouble();
        
        double si = (p * r * t) / 100;
        System.out.println("Simple Interest: " + si);
    }
    
    // 15. Calculate Compound Interest
    // Algorithm: CI = P(1 + r/100)^t - P
    public static void compoundInterest() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Principal, Rate, Time: ");
        double p = sc.nextDouble();
        double r = sc.nextDouble();
        double t = sc.nextDouble();
        
        double amount = p * Math.pow((1 + r/100), t);
        double ci = amount - p;
        System.out.println("Compound Interest: " + ci);
    }
    
    // 16. Perimeter of Rectangle
    // Algorithm: Perimeter = 2 * (length + width)
    public static void rectanglePerimeter() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter length and width: ");
        double length = sc.nextDouble();
        double width = sc.nextDouble();
        
        double perimeter = 2 * (length + width);
        System.out.println("Perimeter of rectangle: " + perimeter);
    }
    
    // 17. Sum of Even Numbers in Range
    // Algorithm: Loop through range, add even numbers
    public static void sumEvenRange() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter start and end of range: ");
        int start = sc.nextInt();
        int end = sc.nextInt();
        
        int sum = 0;
        for (int i = start; i <= end; i++) {
            if (i % 2 == 0) {
                sum += i;
            }
        }
        System.out.println("Sum of even numbers: " + sum);
    }
    
    // 18. Check Palindrome
    // Algorithm: Reverse the number and compare with original
    public static void checkPalindrome() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        
        int original = num;
        int reversed = 0;
        
        while (num > 0) {
            reversed = reversed * 10 + num % 10;
            num /= 10;
        }
        
        if (original == reversed) {
            System.out.println(original + " is a palindrome");
        } else {
            System.out.println(original + " is not a palindrome");
        }
    }
    
    // 19. Sum of Digits
    // Algorithm: Extract each digit and add to sum
    public static void sumOfDigits() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        
        int sum = 0;
        while (num > 0) {
            sum += num % 10;
            num /= 10;
        }
        System.out.println("Sum of digits: " + sum);
    }
    
    // 20. Sum of Even Digits
    // Algorithm: Extract digits, add only even ones
    public static void sumEvenDigits() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        
        int sum = 0;
        while (num > 0) {
            int digit = num % 10;
            if (digit % 2 == 0) {
                sum += digit;
            }
            num /= 10;
        }
        System.out.println("Sum of even digits: " + sum);
    }
    
    // 21. Sum of Odd Digits
    // Algorithm: Extract digits, add only odd ones
    public static void sumOddDigits() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        
        int sum = 0;
        while (num > 0) {
            int digit = num % 10;
            if (digit % 2 == 1) {
                sum += digit;
            }
            num /= 10;
        }
        System.out.println("Sum of odd digits: " + sum);
    }
    
    // 22. Sum of Prime Digits
    // Algorithm: Extract digits, add only prime ones (2, 3, 5, 7)
    public static void sumPrimeDigits() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        
        int sum = 0;
        while (num > 0) {
            int digit = num % 10;
            if (digit == 2 || digit == 3 || digit == 5 || digit == 7) {
                sum += digit;
            }
            num /= 10;
        }
        System.out.println("Sum of prime digits: " + sum);
    }
    
    // 23. Count Digits
    // Algorithm: Keep dividing by 10 until number becomes 0
    public static void countDigits() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        
        if (num == 0) {
            System.out.println("Number of digits: 1");
            return;
        }
        
        int count = 0;
        while (num > 0) {
            count++;
            num /= 10;
        }
        System.out.println("Number of digits: " + count);
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Java Practice Programs Menu:");
        System.out.println("1. Multiply Floats    2. Swap Numbers");
        System.out.println("3. Even/Odd          4. Largest of 3");
        System.out.println("5. LCM               6. GCD");
        System.out.println("7. Prime Numbers     8. Leap Year");
        System.out.println("9. Armstrong         10. Neon Number");
        System.out.println("11. Vowel/Consonant  12. Factorial");
        System.out.println("13. Fibonacci Sum    14. Simple Interest");
        System.out.println("15. Compound Interest 16. Rectangle Perimeter");
        System.out.println("17. Sum Even Range   18. Palindrome");
        System.out.println("19. Sum Digits       20. Sum Even Digits");
        System.out.println("21. Sum Odd Digits   22. Sum Prime Digits");
        System.out.println("23. Count Digits");
        
        System.out.print("\nChoose program (1-23): ");
        int choice = sc.nextInt();
        
        switch(choice) {
            case 1: multiplyFloats(); break;
            case 2: swapNumbers(); break;
            case 3: checkEvenOdd(); break;
            case 4: findLargest(); break;
            case 5: findLCM(); break;
            case 6: System.out.print("Enter two numbers: "); 
                   int a = sc.nextInt(), b = sc.nextInt();
                   System.out.println("GCD: " + findGCD(a, b)); break;
            case 7: displayPrimes(); break;
            case 8: checkLeapYear(); break;
            case 9: checkArmstrong(); break;
            case 10: checkNeon(); break;
            case 11: checkVowelConsonant(); break;
            case 12: findFactorial(); break;
            case 13: fibonacciEvenSum(); break;
            case 14: simpleInterest(); break;
            case 15: compoundInterest(); break;
            case 16: rectanglePerimeter(); break;
            case 17: sumEvenRange(); break;
            case 18: checkPalindrome(); break;
            case 19: sumOfDigits(); break;
            case 20: sumEvenDigits(); break;
            case 21: sumOddDigits(); break;
            case 22: sumPrimeDigits(); break;
            case 23: countDigits(); break;
            default: System.out.println("Invalid choice!");
        }
        
        sc.close();
    }
}