package module1Programs;

import java.util.Scanner;

public class CondStatement 
{
	public static void main(String[] args) 
	{
		Scanner s1=new Scanner(System.in);
		System.out.println("Please enter your age?");
		int age=s1.nextInt();
		if(age>=18)
		{
			System.out.println("Allow them for voting");
		}
		else
		{
			System.out.println("Dont Allow them for voting");
		}
		s1.close();
	}
}
