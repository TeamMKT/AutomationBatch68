package moudul2.prograns;
abstract class AClass                 //ABSTARCT CLASS-This is what we will exposing to 
//3rd party companies
{   
	abstract void method1();        //ABSTARCT Method-This is what we will exposing to 
	//3rd party companies
}//100% Abstarction-Complete Hiding the implmentation
public class BClass extends AClass        //Concrete CLASS
{
	void method1()//concrete method
	{
		System.out.println("Real Logic will be Present");
	}
	public static void main(String[] args) 
	{
		
	}
}
