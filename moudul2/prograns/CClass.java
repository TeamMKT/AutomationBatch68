package moudul2.prograns;
abstract class LClass
{
	abstract void E();
	abstract void F();
}//Abstraction=100%
abstract class KClass extends LClass
{
	abstract void A();
	abstract void B();
}//Abstraction=100%
public class CClass extends KClass
{
	void A() 
	{
		System.out.println("Original Logic 1");
	}
	void B() 
	{
		System.out.println("Original Logic 2");
	}
	static void C()
	{
		System.out.println("Keeping some logic 1");
	}
	static void D()
	{
		System.out.println("Keeping some logic 2");
	}
	public static void main(String[] args) 
	{
		
	}
	
	void E() {
		
	}
	void F() {
		
	}
	
}
