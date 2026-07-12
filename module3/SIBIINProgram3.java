package module3;
public class SIBIINProgram3 
{
	//below this is SIB
	static
	{
		System.out.println("SIB ");
	}
	static
	{
		System.out.println("SIB 2");
	}
	//below this is IIB
	{
		System.out.println("IIB ");
	}
	{
		System.out.println("IIB 2");
	}
	SIBIINProgram3()
	{
		System.out.println("Cons 1  ");
	}
	SIBIINProgram3(int a)
	{
		System.out.println("Cons 2");
	}
	public static void main(String[] args)	//Main Method
	{
	
		System.out.println("Main Method ");
		new SIBIINProgram3();
		new SIBIINProgram3(100);

	}
}
