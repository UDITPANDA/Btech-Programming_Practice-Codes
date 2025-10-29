//import java.util.*;
/*class checkArmstrong{
		checkArmstrong() {
        Scanner sc = new Scanner(System.in);
        //System.out.print("Enter a number: ");
		System.out.println("Enter the renge:");
		int range=sc.nextInt();
        for(int num=0;num<=range;num++){//sc.nextInt();
        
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
	}
}*/

import java.util.Scanner;

class Armstrong1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the range:");
        int range = sc.nextInt();

        for (int i = 1; i <= range; i++) {
            int sum = 0;
            int digit = 0;
            int m = i;

            // Count the number of digits
            while (m != 0) {
                m /= 10;
                digit++;
            }

            int n = i;
            // Calculating sum of digits raised to power 'digit'
            while (n != 0) {
                int r = n % 10;
                sum += (int) Math.pow(r, digit);
                n /= 10;
            }

            // Check Armstrong condition
            if (sum == i) {
                System.out.println("Armstrong number: " + i);
            }
        }

        sc.close();
    }
}


/*
//if 3^4
int r;
int digit;//got from digit's while loop.
for(int j=1;j<digit;j++){
	r=r*r;
} 
*/


/*class Armstrong1{
	public static void main(String[] args){
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter the renge:");
	int range=sc.nextInt();
	for (int i=1;i<=range;i++){
		int sum=0;
		int digit=0;
		int m=i;//to store a copy of i's value for while loop.
		while(m!=0){
			m/=10;//to get division number, m=153, m/=10::15.3, :->15
			digit++;
			}
			int n=i;//another storing for while looping
		while(n!=0){
		int r=n%10;
		sum+= (int)Math.pow(r,digit);
		/*else use:
		for(int j=1;j<digit;j++){
				r=r*r;
				}//
		i/=10;
			}
		if(sum==i)
		System.out.println("Armstrong"+i);
		else
			System.out.println("Not Armstrong");
		}
	}
}*/













/*public static void checkArmstrong() {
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
	// n=abc= digit=3, if a^3+b^3+c^3=abc, then abc is Armstrong.*/