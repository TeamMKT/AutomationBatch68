package module3;
public class SIBIINProgram2 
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
	public static void main(String[] args)	//Main Method
	{
	
		System.out.println("Main Method ");
		new SIBIINProgram2();
		new SIBIINProgram2();

	}
}
