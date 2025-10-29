// program to print reverse and evaluate palindrom.
//in-1234, out-4321
// if in-1234321, out-1234321, in==out, palindrom. else, not palindrom.

import java.util.*;
public class reverse{
	public static void main(String[] args){
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter a number");
		int num = sc.nextInt();
		int temp = num;
		int rev=0;
		int rem;
		while(num!=0)
		{
			rem=num%10;
			rev=rev*10+rem;
			num=num/10;
			
		}
		System.out.println("Reverse number is:"+rev);
		if(temp==rev){
			System.out.println("Number is a palindrom.");
		}
		else 
			System.out.println("Number isn't a palindrom.");
	}
}
/*
s1// num=1234!=0==true
		rem=1234%10; 4----a
		num=1234/10= 123 //here we took .4 and set that 4 as remeander.
		
s2//num=123!=0==true
		rem=1234%10; 3----b
		num=123/10= 12//here we took .3 and set that 3 as remeander.
		
s3//num=12!=0==true
		rem=1234%10; 2----c
		num=12/10= 1 //here we took .2 and set that 2 as remeander.
		
s4//num=1!=0==true
		rem=1234%10; 1----d
		num=1/10=  //here we took .1 and set that 1 as remeander.
s5// prints output = 4321.

s6// then we compare the rev to temp, which we declared with asingning the same value as num.
->$)if temp==rev, palindrom.
		else, not palindrom.
		*/