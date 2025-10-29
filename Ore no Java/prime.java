//Prime number check program
import java.util.Scanner;
class prime{
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter a number:");
		//int range = sc.nextInt();
		int num = sc.nextInt();
		int sum=0;
		//int f=0;
		for(int j=1;j<num;j++)
		{	int f=0;
		for(int i=2;i<j;i++)
		{
			if(j%i==0)
			{	//sum+=i;
				f=1;
				break;
			}
		}
		if(f==0)
		System.out.println(j/*+"Number is a prime."*/);
		sum+=j;
	/*for(int k=1;k<=num;k++)
	{
		sum+=k;
		System.out.println("Sum is: "+sum);
	}*/
		//System.out.println("Sum is: "+sum);
			/*else 
				System.out.println(j+"Number isn't a prime, it's a Composite number.");*/
	}System.out.println("Sum is: "+sum);
	}	
}
/*
here, we declare 3 variables, i, f, num.
1)num is to input a number.
2)prime numbers only divides by themself and 1 to give 0 as remeander.
3)hense, we initialize the i=2 till num-1.
{{0,1,[a,b,c,......,num-1],num}, here we select all numbers between 1 and the provided number num}.(in for loop)
4)under for loop, in first if, give condition (num%i==0),it checks if number gives remeander '0' with i, other than itself and '1'.
5) if the number gives 0 as remeander, f=1 comes, indicating number isn't prime, then break takes command out of loop./-6.
6)out of for loop, in the condition of second if(f==0), indicating when (num%1!=0), it prints "Number is a Prime".
7)else, it prints "Number isn't a prime". */