//Program to StickBreak according to Isoparity.
/*1. Read integer T (number of test cases)

2. Repeat for each test case:
    a. Read integers N and X
    b. If X >= N:
           Output "NO"   # can't get a piece equal to or longer than original
       Else if (N % 2 == X % 2):
           Output "YES"  # same parity → possible
       Else:
           Output "NO"   # different parity → impossible
*/
/*You have a stick of length N. You can break it into 2 or more parts-
-where all parts have the same parity (all odd lengths or all even lengths).
 You need to check if a piece of length X can be obtained while keeping that parity rule.*/
import java.util.*;

class Breck{
	/*public boolean*/void canbreck(int N, int X)
	{
		if(X>=N){System.out.println("Invalid Input");//return false;
			}
			//if((N%2!=0)&&(X%2!=0))
		else if((N%2==0)&&(X%2==0)||(N%2!=0)&&(X%2!=0)){
				System.out.println("Can Breck");
				//return true;
			}else{
				System.out.println("Can not Breck");//return false;
		}
		
	}
	//void Display(){}
	
}
class Stick{
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		Breck br=new Breck();
		int StickLength=sc.nextInt();
		int Piece=sc.nextInt();
		br.canbreck(StickLength,Piece);
		
		
	}
}