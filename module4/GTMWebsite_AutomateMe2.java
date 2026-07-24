package module4;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class GTMWebsite_AutomateMe2 
{
	public static void main(String[] args) throws InterruptedException 
	{
		ChromeDriver driver=new ChromeDriver();		
		driver.get("https://grotechminds.com/registeration-form/");
		Thread.sleep(5000);
		WebElement gender=	driver.findElement(By.xpath("//select[@id='gender']"));
		Thread.sleep(3000);
		gender.sendKeys(Keys.ARROW_DOWN);
		Thread.sleep(2000);
		gender.sendKeys(Keys.ARROW_DOWN);
		Thread.sleep(2000);
		gender.sendKeys(Keys.ARROW_DOWN);

		
	}
}