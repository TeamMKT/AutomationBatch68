package module1Programs;
import java.lang.Math;
public class ASMDM 
{	
	
	static void add()//family 1
	{
		final int a=100;//local Varibale
		  a=10;//this is how we can update the value of local variable
		int b=200;//local Varibale
		int c=b+a;//local Varibale
		System.out.println(c);
	}
	static void sub()//family 2	
	{
		int a=100;//local Varibale
		int b=200;//local Varibale
		int c=b-a;//local Varibale
		System.out.println(c);
	}
	static void mul()
	{
		int a=100;//local Varibale
		int b=200;//local Varibale
		int c=b*a;//local Varibale
		System.out.println(c);
	}
	static void div()
	{
		int a=100;//local Varibale
		int b=200;//local Varibale
		int c=b/a;//local Varibale
		System.out.println(c);
	}
	static void mod()
	{
		int a=10;//local Varibale
		int b=26;//local Varibale
		int c=b%a;//local Varibale
		System.out.println(c);
	}
	public static void main(String[] args) 
	{
		add();
		sub();
		mul();
		div();
		mod();
	}
}
