import java.util.*;
import java.io.*;
public class jprogram{
	public static void main(String[] args){
		//Scanner sc=new Scanner(System.in);
	System.out.print(/*"1st command argument: "*/args[0]+" ");
	System.out.print(/*"2nd command argument: "*/args[1]+" ");
	System.out.print(/*"3rd command argument: "*/args[2]+".");
	
	//System.out.println("Enter two numbers: ");
	int a=Integer.parseInt(args[3]);
	int b=Integer.parseInt(args[4]);
	int c=a*b;
	System.out.println("Product is: "+c+"$");
	
	}
}