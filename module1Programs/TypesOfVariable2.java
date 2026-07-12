package module1Programs;
public class TypesOfVariable2 
{
	int NumberOfDays=365;//global variable-Instance Variable
	static int a=10;//global variable
	static int b=20;//global variable
	
	void add()
	{
	int d=	NumberOfDays+a+b;
	}
	public static void main(String[] args) 
	{
		a=100;//this is how you can update the value of Global Variable
		//which is static in nature
		TypesOfVariable2 t1=new TypesOfVariable2();
		t1.NumberOfDays=366;//this is how you can update the value of Global Variable
		//which is non static in nature
		
	}
}
;