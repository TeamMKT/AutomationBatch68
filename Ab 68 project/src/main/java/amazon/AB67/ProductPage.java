package amazon.AB67;

import java.time.Duration;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ProductPage 
{
	WebDriver driver;
	WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));

	//step 1:
	@FindBy(id="add-to-cart-button")
	private WebElement cartButton;

	//step 2:
	
	
	public void clickingOnCart() throws InterruptedException
	{
		wait.until(ExpectedConditions.elementToBeClickable(cartButton));
		cartButton.click();
	}
	
	public ProductPage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
}
