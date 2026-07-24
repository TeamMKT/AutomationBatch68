package module4;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FacebookLogin 
{
	public static void main(String[] args) throws InterruptedException 
	{
		ChromeDriver driver=new ChromeDriver();		
		driver.get("https://www.facebook.com");
		Thread.sleep(3000);
		WebElement emailid=	driver.findElement(By.name("email"));
		emailid.sendKeys("8009900785");
		Thread.sleep(3000);


		WebElement password=	driver.findElement(By.name("pass"));
		password.sendKeys("aniudchh8656yh"+Keys.ENTER);
		Thread.sleep(3000);	

		
	}
}