//import java.util.*;

class A{
	String message="Hallo mienstaghstz.";
	System.out.println(+message);
	int aloo(){
		int a=12;
		
		return a;
	}
}
class G{
	int gajar(){
		int a=22;
		return a;
	}
}
class P{
	int pyaj(){
		int a=32;
		return a;
	}
}
public class objctcd{
	public static void main(String[] args){
		A ob1=new A();
		G ob2=new G();
		P ob3=new P();
		System.out.println(ob1.message);
		System.out.println(ob1.aloo());
		System.out.println(ob2.gajar());
		System.out.println(ob3.pyaj());
		
	}
}