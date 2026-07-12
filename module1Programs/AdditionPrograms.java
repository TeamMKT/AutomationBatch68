package module1Programs;
public class AdditionPrograms 
{
	 void add(int a,int b)//local variables
	{
			System.out.println("Method 1");
	}
	 void add(int a,double b)//local variables
	{
		System.out.println("Method 2");
	}
	static void add(double a,int b)//local variables
	{
		System.out.println("Method 3");
	}
	static void add(double a ,double b)//local variables
	{
		System.out.println("Method 4");
	}
	static void add(int a, int b,double c)//local variables
	{
		System.out.println("Method 5");
	}
	public static void main(String[] args) 
	{
		AdditionPrograms a1=new AdditionPrograms();//local variables
		a1.add(90,70);
		a1.add(90,70.1);
		add(90.3,70);
		add(90.1,70.9);
		add(90,70,1.1);

	}
}
