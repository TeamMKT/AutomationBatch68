package module1Programs;

import java.util.Scanner;

public class AreaOFSqaure 
{
	
	public static void main(String[] args) 
	{
		Scanner s1=new Scanner(System.in);
		System.out.println("Please Enter The Value Of A:");
		double a=s1.nextDouble();
		double c=a*a;
		System.out.println("Area of Sqaure is:-");
		System.out.println(c);
		s1.close();
		
	}
}
