import java.util.*;
class num{
	Scanner sc=new Scanner(System.in);
	void perfectnumber(){
		System.out.println("Enter a number: ");
		int n=sc.nextInt();
		int sum=0;
		int m=n;
		for(int i=1;i<=m/2;i++){
			if(m%i==0){
				sum+=i;
			}
			if(sum==n){
				System.out.println("The number is a Perfect number.");
			}
		}
	}
	/*void rangeperfect(){
		System.out.println("Enter the range: ");
		int range=sc.nextInt();
		for (int i = 1; i <= range; i++) {
            int sum = 0;
            int m = i;
			for(int j=1;j<=m/2;j++){
				if(m%j==0){
					sum+=j;
				}
				if(sum==i){System.out.println(i);}
			}
			
		}

	}*/
	/*void neon(){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the range: ");
        int range = sc.nextInt();
        for (int i=1;i<=range;i++){
        int square = i*i;
        int sum = 0;
        
        while (square > 0) {
            sum += square % 10;
            square /= 10;
        }
        
        if (sum == i) {
            System.out.println(i + " is a Neon number");
        }
		}
	}*/
	/*void Auto(){
		take a number, calculate digit, calculate square of number
		var temp=10^digit.
		result=square%temp
		if (temp==result)==automorphic.*/
		/*System.out.println("Enter a number: ");
		int n=sc.nextInt();
		int digit=0;
		int temp=n;
	while(temp!=0){
		n=n/10;
		digit++;
	}
	int square=(int)Math.pow(n,n);
	int result=square%temp;
	if(temp==result){
		System.out.println("Number is Automorphic.");
	}*/
	/*void Auto() {
        System.out.println("Enter a number: ");
        int n = sc.nextInt();
        int number = n;   // Preserve original number for comparison

        int digit = 0;
        int temp = n;

        // Count number of digits
        while (temp != 0) {
            temp /= 10;
            digit++;
        }

        int square = n * n;
        int mod = (int) Math.pow(10, digit);
        int result = square % mod;

        if (result == number) {
            System.out.println(number + " is Automorphic.");
        } else {
            System.out.println(number + " is NOT Automorphic.");
        }
    }*/
}
class numbers{
	public static void main(String[] args){
		num n1=new num();
		//n1.perfectnumber();
		//n1.rangeperfect();
		//n1.neon();
		//n1.Auto();
	}
}