package moudul2.prograns;
class B4
{
	B4()
	{
		this(500);
		System.out.println("C1");
	}
	B4(int a)
	{
		System.out.println("C2");
	}
}
public class B3  extends B2
{
	B3()
	{	
		this(10);
		System.out.println("C3");
	}
	B3(int a)
	{
		super();
		System.out.println("C4");
	}
	public static void main(String[] args) 
	{
		new B3();
	}
}
