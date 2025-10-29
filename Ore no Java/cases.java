import java.util.*;
class cases{
	int a;
	int b;
	int c;
	int mult(int x, int y){
		a=x;
		b=y;
		c=a*b;
		return c;
	}
	void EO(int x){
		a=x;
		if(x%2==0)
			System.out.println("Even");
		else
			System.out.println("Odd");
	}
	int LCM(int x, int y){
		a=x;
		b=y;
		int lcm;
		int max;
		if(x>y)
			max=x;
		else
			max=y;
		while(true)
		{ if((max%x==0)&&(max%y==0))
			{lcm=max;
			break;
			}
		max++;
		}
		System.out.println("LCM is "+lcm);
		
		return lcm;
		
	}
	/*int fibonacci(int x){
		int g;
		while()
	}*/
	
	void display(){System.out.println("The multiplication of "+a+" and "+b+"="+c);
		//System.out.println();
	}
	
	public static void main(String[] args){
		cases c1=new cases();
		Scanner sc=new Scanner(System.in);
		
		int A=sc.nextInt();
		int B=sc.nextInt();
		c1.mult(A,B);
		c1.display();
		c1.EO(A);
		c1.LCM(A,B);
		
		
		sc.close();
	}
	
}
/*if(a>b){
		if(a>c){
			System.out.println("Greatest number is:"+(great = a));
		}
		else{
			System.out.println("Greatest number is:"+(great = c));
		}
		if(b>c){
			System.out.println("Greatest number is:"+(great = b));
		}
		else{
			System.out.println("Greatest number is:"+(great = c));
		}
	}
	else{
		System.out.println("Greatest number is:"+(great = c));
	}
*/