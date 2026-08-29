package amazon.AB67;

import java.time.Duration;
import java.util.NoSuchElementException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;

public class LoginPage 
{
	WebDriver driver;
//	WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
	FluentWait<WebDriver> wait=new FluentWait<WebDriver>(driver).withTimeout(Duration.ofSeconds(13)).pollingEvery(Duration.ofSeconds(1)).ignoring(NoSuchElementException.class);

	//step 1:
	@FindBy(name="email")
	private WebElement emailId;
	
	@FindBy(id="continue")
	private WebElement continuebutton;

	@FindBy(name="password")
	private WebElement password;
	
	@FindBy(id="signInSubmit")
	private WebElement siginin;
	
	//step 2:
	public void enteringUsername() throws InterruptedException
	{
		wait.until(ExpectedConditions.visibilityOf(emailId));
		emailId.sendKeys("8293476245");
		
	}
	
	public void enteringPassword() throws InterruptedException
	{
		wait.until(ExpectedConditions.visibilityOf(password));

																																					password.sendKeys("Arjun@@1234");
		
	}
	public void clickingOnContinnueButton() throws InterruptedException
	{
		wait.until(ExpectedConditions.elementToBeClickable(continuebutton));
		continuebutton.click();
		
	}
	public void clickOnSignin() throws InterruptedException
	{
		Thread.sleep(2000);
		siginin.click();
		
	}
	
	public LoginPage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
}
