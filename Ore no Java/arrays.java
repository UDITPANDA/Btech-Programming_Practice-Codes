import java.util.*;
class arrays{
	public static void main(String[] args){
		//Scanner sc=new Scanner(System.in);
		/*int arr[]={1,2,3,4,5};
		int n=arr.length;
		int sum=0;
		for(int i=0;i<n;i++) //for straight order
		//for(int i=n-1;i>=0;i--)
		{
			System.out.println(sum);
			sum+=arr[i];
			//System.out.println("Sum of elements: "+sum);
		}
		System.out.println("Sum of elements: "+sum);*/
		
		
		/*int[] num= {1,2,3,86,4,55,5};
		int n=num.length;   

        int Largest = num[0]; // Start with the first element
		int Second_Largest=;

        for (int i = 1; i < n; i++) {
            if (num[i] > Largest){//> for largest {
             Largest = num[i]; // Update if current is greater
            }
			Second_Largest=largest
        }
		
        System.out.println("2nd Largest element: " + Second_Largest);
	}
}*/


/*
itterating the i, we compare for the if condition.

	/*int arr[]={1,2,3,4,5,6,7,8,9,10};
	int L=arr.length;
	//int[] arr2=new int[L];
	int temp;
	int F=0;
	int B=L-1;
	while(F<B){
		temp=arr[F];
		arr[F]=arr[B];
		arr[B]=temp;
		F++;
		B--;
	}
	for(int i=0;i<L;i++){
		System.out.println("Reverse Array is:"+arr[i]);
	}*/
	
	int arr[]={50,10,20,60,40,70};
	int L=arr.length;
	int Fourthlarge=-1;
	int Thirdlarge=-1;
	int Secondlarge=-1;
	int large=-1;
	for(int i=0;i<L;i++){
		if(arr[i]>large)
		{
		Fourthlarge=Thirdlarge;
		Thirdlarge=Secondlarge;
		Secondlarge=large;
		large=arr[i];
		}
	else if(arr[i]>Secondlarge)//&&arr[i]!=large
		{
		Fourthlarge=Thirdlarge;
		Thirdlarge=Secondlarge;
		Secondlarge=arr[i];//-1;, 
		}
		else if(arr[i]>Thirdlarge){
			Thirdlarge=arr[i];
		}
		else if(arr[i]>Fourthlarge){
			Fourthlarge=arr[i];
		}
	}
	System.out.println("Largest = "+large);
	System.out.println("Secondlargest ="+Secondlarge);
	System.out.println("Thirdlargest = "+Thirdlarge);
	System.out.println("Fourthlargest = "+Fourthlarge);
	
	
	
	/*int arr[]={2,4,3,5,5,6,4,6,7,5,7,8,4,6,4,10,9,7,8,6,5,8,5,};
	int L=arr.length;
	System.out.println("Enter an element to search:");
	int num = sc.nextInt();
	int count=0;
	for(int i=0;i<=L-1;i++){
		if(arr[i] == num){
			System.out.println("Element found at Index = "+i);
			count++;
			System.out.println("The element appeared "+count+" times in the Array.");
		}
		
		//else{System.out.println("Element not found.");}
		//break;
	}*/
	
	/*for(int i=L-1;i>=0;i--)
	{
		arr2[j]=arr1[i];
		//System.out.println("Reverse Array is:"+arr2[j]);
		j++;
	}//System.out.println("Real Array is:"+arr2[i]);
	for(int i=0;i<L;i++){
		System.out.println("Reverse Array is:"+arr2[i]);
	}*/
	//sc.close();
	}
	
}