import java.util.Scanner;

public class SWITCH{//1
	public static void main(String[] args){//2
		
		Scanner sc = new Scanner(System.in);
		
		while(true){//3*
		 System.out.print("Enter month number (1-12): ");
		 int month = sc.nextInt();
		System.out.println("Enter the day of week:");
		int day = sc.nextInt();
		
		switch(month){//beta
			case 1:
			System.out.println("January");
			break;
			case 2:
			System.out.println("February");
			break;
			case 3:
			System.out.println("March");
			break;
			case 4:
			System.out.println("April");
			break;
			case 5:
			System.out.println("May");
			break;
			case 6:
			System.out.println("June");
			break;
			case 7:
			System.out.println("July");
			break;
			case 8:
			System.out.println("August");
			break;
			case 9:
			System.out.println("September");
			break;
			case 10:
			System.out.println("October");
			break;
			case 11:
			System.out.println("November");
			break;
			case 12:
			System.out.println("December");
			break;
		default:
			System.out.println("Invalid Input.");
		}//beta
		
	switch(day){//4^
			case 1:
			System.out.println("Sunday");
			break;
			case 2:
			System.out.println("Monday");
			break;
			case 3:
			System.out.println("Tuesday");
			break;
			case 4:
			System.out.println("Wednesday");
			break;
			case 5:
			System.out.println("Thursday");
			break;
			case 6:
			System.out.println("Friday");
			break;
			case 7:
			System.out.println("Saturday");
			break;
		default:
			System.out.println("Invalid Input.");
		/*4*/}
		
		System.out.println("Do you want to check another day? (y/n):");
            char choice = sc.next().charAt(0);

            if (choice != 'y' && choice != 'Y') {//a
                System.out.println("Thanks for using.");
			break;}//a
				
		}//3
	}//2
	
}//1