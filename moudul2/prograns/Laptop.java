package moudul2.prograns;
public class Laptop 
{
	Laptop(int a)
	{
		System.out.println("Constructro 1");
	}
	Laptop(double c)
	{
		this(500);
		System.out.println("Constructro 2");
	}
	Laptop(String c)
	{
		this(78.9);
		System.out.println("Constructro 3");
	}
	Laptop(char d)
	{
		this("Automation");
		System.out.println("Constructro 4");
	}
	public static void main(String[] args) 
	{
		new Laptop('X');
		
	}
}
