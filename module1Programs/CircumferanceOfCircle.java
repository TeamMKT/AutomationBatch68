package module1Programs;

import java.util.Scanner;

public class CircumferanceOfCircle 
{
	
	public static void main(String[] args) 
	{
		Scanner s1=new Scanner(System.in);//local variable
		System.out.println("Please Enter The Value Of R:");
		double r=s1.nextInt();//local variable
		double c=2*Math.PI*r;//local variable
		System.out.println("Circumferance of circle is:-");
		System.out.println(c);
		s1.close();
	}
}
