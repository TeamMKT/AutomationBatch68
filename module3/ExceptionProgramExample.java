package module3;

public class ExceptionProgramExample 
{
	public static void main(String[] args) 
	{
		try {
		int a=1/1;
		System.out.println(a);
		}
		catch(ArithmeticException a)
		{
			System.out.println("Hanlded The Exception");
		}
		
		
	}
}
