package module1Programs;

import java.util.Scanner;

public class HumanINputATRunTime 
{
	
	public static void main(String[] args) 
	{
		Scanner s1=new Scanner(System.in);
		System.out.println("Please Enter The Value Of A:");
		int a=s1.nextInt();
		System.out.println("Please Enter The Value Of B:");
		int b=s1.nextInt();
		int c=a+b;
		System.out.println("Output is:-");
		System.out.println(c);
		s1.close();
	}
}
