package amazon.AB67;

import java.time.Duration;
import java.util.NoSuchElementException;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;

public class HomePage 
{
	WebDriver driver;
	FluentWait<WebDriver> wait=new FluentWait<WebDriver>(driver).withTimeout(Duration.ofSeconds(13)).pollingEvery(Duration.ofSeconds(1)).ignoring(NoSuchElementException.class);

	//WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
	//step 1:
	@FindBy(xpath="//span[@class='nav-line-2 ']")
	private WebElement accountandList;
	
	@FindBy(xpath="//a[@class='nav-action-signin-button']")
	private WebElement signin;
	
	@FindBy(xpath="//span[text()='Sign Out']")
	private WebElement signOut;
	

	@FindBy(id="twotabsearchtextbox")
	private WebElement search;
	
	//step 2:
	public void hoverOverOnAccountAndList(WebDriver driver) throws InterruptedException
	{
		
	//	wait.until(ExpectedConditions.visibilityOf(accountandList));
		Thread.sleep(3000);
		Actions a1=new Actions(driver);
		a1.moveToElement(accountandList).perform();
		
	}
	
	public void clickOnSignin() throws InterruptedException
	{
		
		wait.until(ExpectedConditions.elementToBeClickable(signin));
		signin.click();
		
	}
	public void searchingTheProduct() throws InterruptedException
	{
		
		wait.until(ExpectedConditions.visibilityOf(search));
		search.sendKeys("Shoe"+Keys.ENTER);
		
	}
	public void clickOnSignOut() throws InterruptedException
	{
		
		Thread.sleep(2000);
		signOut.click();
		
	}
	public HomePage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
}
