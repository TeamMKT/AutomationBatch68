package moudul2.prograns;
abstract class N2   //this is going to be exposed
{
	abstract void method1();//this is going to be exposed
	abstract void method2();//this is going to be exposed
	static void method3()  //This is concerete Method
	{
		System.out.println("1 Its logic is being exposed");
	}
	static void method4()  //This is concerete Method
	{
		System.out.println("2 Its logic is being exposed");
	}
	
}//50% abstraction
public class N1 extends N2
{
	public static void main(String[] args)
	{
		
	}
	void method1() 
	{
		System.out.println("Real logic 1");//not going to be exposed
	}
	void method2() 
	{
		System.out.println("Real logic 2");//not going to be exposed
	}
}
