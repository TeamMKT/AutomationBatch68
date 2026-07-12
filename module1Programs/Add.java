package module1Programs;

public class Add 
{
	static int addition(int a,int b)
	{
		int sum=a+b;
		return sum;
	}
	static int sub(int a,int b)
	{
		int c=a-b;
		return c;
	}
	static int mul(int a,int b)
	{
		int c=a*b;
		return c;
	}
	public static void main(String[] args) 
	{
		System.out.println(addition(11,54));
	}
}
