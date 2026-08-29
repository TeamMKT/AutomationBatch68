package amazon.AB67;

import org.testng.annotations.Test;

import utility.BaseTest;

public class TC4_LoginSearchingAddingToCart extends BaseTest
{
	@Test
	public void loginSearchingAddingToCart() throws InterruptedException
	{
		HomePage homepage=new HomePage(driver);
		homepage.hoverOverOnAccountAndList(driver);
		homepage.clickOnSignin();
		
		LoginPage loginpage=new LoginPage(driver);
		loginpage.enteringUsername();
		loginpage.clickingOnContinnueButton();
		loginpage.enteringPassword();
		loginpage.clickOnSignin();
		
		
		homepage.searchingTheProduct();
		
		
		SearchResultPage searchresultpage=new SearchResultPage(driver);
		searchresultpage.clickingOnproductAndMovingTheCOntrolToCHildWindow(driver);
		
		ProductPage productpage=new ProductPage(driver);
		productpage.clickingOnCart();
		
	}
}
