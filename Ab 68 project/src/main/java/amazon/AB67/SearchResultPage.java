package amazon.AB67;

import java.time.Duration;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SearchResultPage 
{
	WebDriver driver;
	WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));

	//step 1:
	@FindBy(xpath="//a[@class='a-link-normal s-no-outline']")
	private List<WebElement> allproduct;

	//step 2:
	
	
	public void clickingOnproductAndMovingTheCOntrolToCHildWindow(WebDriver driver) 
	{
		allproduct.get(10).click();
		
		Set<String>	pcid=driver.getWindowHandles();
			Iterator<String> id=		pcid.iterator();
					String parentid=		id.next();
					String childid=		id.next();
		driver.switchTo().window(childid);
	}
	
	public SearchResultPage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
}
