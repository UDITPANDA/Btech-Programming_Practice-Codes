import java.util.Scanner;

public class greatest{//1

	public static void main(String[] args){//2
	
	Scanner sc = new Scanner(System.in);
	
	System.out.println("Enter Three numbers:");
	int a = sc.nextInt();
	int b = sc.nextInt();
	int c = sc.nextInt();
	int great=a;
	
	if(a>b){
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
	sc.close();
	}
}
/*import java.util.Scanner;

public class greatest {

    public static void main(String[] args) {
    
        Scanner sc = new Scanner(System.in);
    
        System.out.println("Enter Three numbers:");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        int great = a;  // Assuming 'a' is initially the greatest

        if (a > b) {
            if (a > c) {
                System.out.println(great = a);  // Corrected println statement
            } else {
                System.out.println(great = c);  // Corrected println statement
            }
            if (b > c) {
                System.out.println(great = b);  // Corrected println statement
            } else {
                System.out.println(great = c);  // Corrected println statement
            }
        } else {
            System.out.println(great = c);  // Corrected println statement
        }
        sc.close();
    }
}
*/