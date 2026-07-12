package moudul2.prograns;
class B2
{
	B2()
	{
		this(100);
		System.out.println("C1");
	}
	B2(int a)
	{
		System.out.println("C2");
	}
}
public class B1  extends B2
{
	B1()
	{	
		System.out.println("C3");
	}
	B1(int a)
	{
		this();
		System.out.println("C4");
	}
	public static void main(String[] args) 
	{
		new B1(100);
	}
}
