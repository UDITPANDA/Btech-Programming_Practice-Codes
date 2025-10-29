import java.util.*;
class Disarium{
	Scanner sc=new Scanner(System.in);
	void dis(int n){
	 System.out.println("Enter a number: ");
        n=sc.nextInt();
        //int number = n;   // Preserve original number for comparison
		int digit = 0;
		int sum=0;
        int temp = n;

        // Count number of digits
        while (temp != 0) {
            temp /= 10;
            digit++;
        }
		int temp2=n;
		while (temp2 > 0) {
            int rem = temp2%10;
            sum += (int)Math.pow(rem, digit);// works as (digit of num)^(number of digits in the num).
			digit--;
            temp2/= 10;
        }
		 if (sum == n) {
            System.out.println(n+" is an Disarium number");
        } else {
            System.out.println(n+" is not an Disarium number");
        }
	}
	//sc.close();
}	
class number1{
	public static void main(String[] args){
		Disarium d1=new Disarium();
		d1.dis(135);
	}
}