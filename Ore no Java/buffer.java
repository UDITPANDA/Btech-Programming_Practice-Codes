import java.io.*;
public class buffer{
	public static void main(String[] args)throws IOException
	{InputStreamReader ir=new InputStreamReader(System.in);
	BufferedReader br=new BufferedReader(ir);
	float a=Float.parseFloat(br.readLine());
	float b=Float.parseFloat(br.readLine());
	float c=a%b;
	
	if(c==0){
		System.out.println(c);
	}
	
	/*int a=Integer.parseInt(br.readLine());
	int b=Integer.parseInt(br.readLine());
	int c=a+b;*/

	System.out.println("Invld");
	}
}