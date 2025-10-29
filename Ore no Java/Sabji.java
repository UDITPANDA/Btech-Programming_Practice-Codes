import java.util.*;
/*class Aloo{
	Aloo(){
		System.out.println("Aloo");
		System.out.println("Baingan");
		System.out.println("Tamatar");
		System.out.println("Pyaj");
	}
}
class Main{
	public static void main(String[] args){
		Aloo A=new Aloo();
		Aloo B=new Aloo();
		Aloo C=new Aloo();
		Aloo D=new Aloo();
		
	}
}*/
class Sabji{
	int much;
	String name;
	Sabji(int Dam,String nam){
		much=Dam;
		name=nam;
	}
	void display(){
		System.out.println(much+" "+name);
	}
	public static void main(String[] args){
		Sabji S1=new Sabji(20,"Potato");
		S1.display();
	}
}