//program for factorial of number
//[(fact(n))=1*2*3*4*-----*n]
import java.util.*;
public class factorial{
	public static void main(String[] args){
	
	Scanner sc=new Scanner(System.in);
	
	System.out.println("Enter a number:");
	int Num= sc.nextInt();
	int i;
	int fact=1;
	
	for(i=1;i<=Num;i++)
			{fact*=i;}
		System.out.println("The factorial of number "+(Num)+" is "+(fact));
	sc.close();
	}
}