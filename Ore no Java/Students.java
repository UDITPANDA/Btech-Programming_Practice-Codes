/*Q/To create a class name-Student,and the class having two data members that is:roll no, name, and also having two methods
1)InsertData, where, we can Insert the roll and name value of Student, and another method is DisplayInfo, where we can display the 
roll no, and name of a Student.
##Creat a object of Student and access all the atributes of Student class.*/
import java.util.*;
class Student{
	int roll;
	String name;
	void InsertData(int r,String n){
		roll=r;
		name=n;
		}
	void DisplayInfo(){
		System.out.println(roll+"-"+name);
	}
}
class Students{
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		Student s1=new Student();
		System.out.println("Enter the Student Name:");
		String Name=sc.nextLine();
		System.out.println("Enter the Roll number:");
		int Roll=sc.nextInt();
		//sc.nextLine();
		
		s1.InsertData(Roll,Name);
		s1.DisplayInfo();
	}
}