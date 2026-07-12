package moudul2.prograns;

public class TestCase1 extends BaseTest              //Child Class
{
	static void addToCart()
	{
		System.out.println("Adding To Cart");
	}
	public static void main(String[] args) 
	{
		System.out.println(z);
		launchBrowser();
		addToCart();
		TestCase1 t1=new TestCase1();
		t1.closingBrowser();
		//whenTestPasses();
		
	}
}
