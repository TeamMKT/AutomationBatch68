package module1Programs;

import java.util.Scanner;

public class AssertKeyword 
{
	public static void main(String[] args) 
	{
		Scanner s1=new Scanner(System.in);
		System.out.println("What is your age?");
		int age=s1.nextInt();
		assert age>18:"Sorry but the age should be atleast 18";
		
		System.out.println("Yes You can Apply for Voter ID");
		s1.close();
	}
}
