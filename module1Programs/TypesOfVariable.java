package module1Programs;
public class TypesOfVariable 
{
	int NumberOfDays=365;//global variable-Instance Variable
	static int a=10;//global variable
	static int b=20;//global variable
	static double z;
	public static void main(String[] args) 
	{
		System.out.println(z);
		TypesOfVariable t1=new TypesOfVariable();
		System.out.println(t1.NumberOfDays);
	}
}
