/*find out area of a rectangle
1)class rect(length,bredth)
func1=insert data
func2= display area
solve by object of rect*/
import java.util.*;
class Rect{
	float Length;
	float Bredth;
	void InsertData(float l,float b){
		Length=l;
		Bredth=b;
		//return area;
	}
	void DisplayArea(){
	float area=Length*Bredth;
		System.out.println("Area of the Rectangle is:"+area);
	}
}
class Rectangle{
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		Rect rc1=new Rect();
		int x=1;
		
		
		System.out.println("/---WELCOME---/");
		System.out.println("1:Continue:");
		System.out.println("0:Exit");
		System.out.println("Enter your Option:");
		int i=sc.nextInt();
		if(i>0)
		{
		System.out.println("Enter the Length of Rectangle:");
		float Length=sc.nextFloat();
		System.out.println("Enter the Bredth of Rectangle:");
		float Bredth=sc.nextFloat();
		rc1.InsertData(Length,Bredth);
		rc1.DisplayArea();
	}else{
		System.out.println("Exiting...");
			}
	
	}
}