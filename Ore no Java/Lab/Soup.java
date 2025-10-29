import java.util.*;
class Tomato{
	static int count=0;
	Tomato(){
		count++;
		System.out.println("Tomatoes needed for Soup are:"+count);
	}
}
class Soup{
	public static void main(String[] args){
		Tomato T1=new Tomato();
		System.out.println("Tomatoes needed for Soup are:"+T1.count);
		Tomato T2=new Tomato();
		System.out.println("Tomatoes needed for Soup are:"+T2.count);
		Tomato T3=new Tomato();
		System.out.println("Tomatoes needed for Soup are:"+T3.count);
		
		System.out.println("Tomatoes needed for Soup are:"+T1.count);
		System.out.println("Tomatoes needed for Soup are:"+T2.count);
		System.out.println("Tomatoes needed for Soup are:"+T3.count);
		
	}
}