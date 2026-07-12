package module1Programs;
public class Methods 
{
	static void add()//static method
	{
	System.out.println("Static Method");	
	}
	 void sub()//nonstatic Method
	{
			System.out.println("Non Static Method");	
	}
	 Methods() //Constrcutor
	 {
			System.out.println("Constructor Method");	
	 }
	public static void main(String[] args) 
	{
		//ClassName referanceVariable=new ClassName();
		Methods m1=new Methods();//this is the syntax of creating an Oject
		m1.sub();//this is how we can the non static method
		add();
		Flipkart f1=new Flipkart();
		
	}
}
