package module1Programs;
public class ThirdProgram 
{
	static void add()
	{
		System.out.println("This is add Method");
		sub();
	}
	static void sub()
	{
		System.out.println("This is subtract method");
	}
	public static void main(String [] args) 
	{
		System.out.println("Start of the main Method");
		add();
		sub();
		sub();

	}
}
