package amazon.AB67;

import org.testng.annotations.Test;

import utility.BaseTest;

public class TC2_LoginToAmazonAndLogout extends BaseTest
{
	@Test
	public void withValidCredentailsandLogout() throws InterruptedException
	{
		HomePage homepage=new HomePage(driver);
		homepage.hoverOverOnAccountAndList(driver);
		homepage.clickOnSignin();
		
		LoginPage loginpage=new LoginPage(driver);
		loginpage.enteringUsername();
		loginpage.clickingOnContinnueButton();
		loginpage.enteringPassword();
		loginpage.clickOnSignin();
		
		homepage.hoverOverOnAccountAndList(driver);
		homepage.clickOnSignOut();
		
		
		
	}
}
