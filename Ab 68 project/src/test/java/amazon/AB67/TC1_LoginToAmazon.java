package amazon.AB67;

import org.testng.annotations.Test;

import utility.BaseTest;

public class TC1_LoginToAmazon extends BaseTest
{
	@Test
	public void withValidCredentails() throws InterruptedException
	{
		HomePage homepage=new HomePage(driver);
		homepage.hoverOverOnAccountAndList(driver);
		homepage.clickOnSignin();
		
		LoginPage loginpage=new LoginPage(driver);
		loginpage.enteringUsername();
		loginpage.clickingOnContinnueButton();
		loginpage.enteringPassword();
		loginpage.clickOnSignin();
		
		//Assertions please do
		
		
	}
}
