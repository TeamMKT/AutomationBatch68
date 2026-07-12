package module1Programs;
public class Flipkart extends Object
{
	
	 Flipkart() //Constrcutor
	 {
			System.out.println("Constructor Method 2");	
	 }
	public static void main(String[] args) 
	{
		new Flipkart();
		Flipkart f1=new Flipkart();
		Methods m1=new Methods();
		m1.sub();
		Methods.add();
		
		Object o1=new Flipkart();//Upcasting
		
	
	}
}
