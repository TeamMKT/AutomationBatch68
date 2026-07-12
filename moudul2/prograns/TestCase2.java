package moudul2.prograns;

public class TestCase2 extends BaseTest              //Child Class
{
	static void addToWishlist()
	{
		System.out.println("Adding To Wishlist");
	}
	public static void main(String[] args) 
	{
		System.out.println(z);
		launchBrowser();
		addToWishlist();
		TestCase2 t1=new TestCase2();
		t1.closingBrowser();
		//whenTestPasses();
		
	}
}
