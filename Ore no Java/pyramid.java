
import java.util.*;
/*俺が此の世界の一番天才電腦科学性だ*/
public class pyramid{
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter the limit");
		int num=sc.nextInt();//for row number.
		int i=0;//row
		//int s=0;
		int j=0;//columnd
		int k=0;
		
		while(num!=0||num>0)
			{//while start
			/*for(i=1;i<=num;i++){//row for, parrent.
				for(j=1;j<=(num-2)*i;j++){//2nd for of space, child-1.
					System.out.print(" ");	//i=1,->i<=num,->j=1,->j<=(space condtn),->print space,->(k-stuff),->k++,->j++,->(i-update, i++);till while is true.
				}
				for(k=1;k<=i;k++){//3rd for of stars, child-2.
					System.out.print(+i+" ");
					//System.out.print(+(k+3)+" "+(j+2)+" "+(i+1)+" ");
				}
				System.out.println();//new line.
			}break;*/  
			/*to stop the parent for without any garbage.*/
			for(i=1;i<=num;i++){	//i itterates from 1 to num.//(i=num;i>=1;i--)->right side
				for(j=1;j<i;j++){	//j itterates from 1 till i, to print space.//(j=1;j<=i;j++)->right side
					System.out.print(" ");
				}
				for(k=1;k<=(num-i+1);k++){// it itterates from 1 to (num-i+1), for 
					System.out.print("*");
				}System.out.println();
			}break;
			
		}//while end 
		
	}//main end
}//class end

/*for( i=1;i<=n;i++){  
for( j=n;j>=i;j--){  
        System.out.print("* ");  
}  
System.out.println();//new line  
} break; 
	
		 /*for (i = 1; i <= n; i++) { //<--<--<--<--<-|command returns for invcrement of i, i++.
        // Print spaces 	^=jumps to initial of j.  |
        for (j = i; j < n; j++) { 				   // |
		//				^=prints the space, j++,->-->-|
            System.out.print(" "); 
        } 
        // Print stars 
        for (k = 1; k <= (2 * i); k++) { 
            System.out.print("* "); 
        } 
        // Move to the next line 
        System.out.print("\n"); 
    }*/
	//WE HAVE TO PRINT WHEN J=I,->J=I-1
    //j/i=	1	2	3	4	5	6	7	8	9	10
	//1		*	*	*	*	*
	//2			*	*	*	*
	//3				*	*	*
	//4					*	*
	//5						*
	//6
	//7
	//8
	//9
   //10
   /*int r=sc.nextInt();
	int i=0;
	int j=0;
	int k=0;
	for(i=1;i<=r;i++)
	{
		for(j=r;j>=i;j--)
		{
			System.out.print(" ");	
			}
		for(k=1;k<=i;k++){
			System.out.print("*");
		}
		System.out.println();
		}*/