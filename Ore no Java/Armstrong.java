import java.util.*;
/*class Prime{
	int num;
	int flag=0;
	static void prime(int n, int f){
		num=n;
		flag=f;
		for(int i=1;i<n;i++){
			f=0;
			for(int j=2;i<j;j++){
				if(i%j==0){
					f=1;
					break;
				}
			}if(f==0)
				System.out.println("The number "+i+" is Prime.");
		}
	}
}*/
class Armstrong{
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
	int num=sc.nextInt();
	int sum=0;
	int digit=0;
	int temp=num;
	while(temp!=0){
		num=num/10;
		digit++;
	}
	while(temp!=0){
		int rem=temp%10;
		sum+= (int)Math.pow(rem,digit);
		num/=10;
	}
	if(sum==num)
		System.out.println("Armstrong");
		else
			System.out.println("Not Armstrong");
	}
}