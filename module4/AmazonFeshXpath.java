package module4;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AmazonFeshXpath 
{
	public static void main(String[] args) throws InterruptedException 
	{
		ChromeDriver driver=new ChromeDriver();		
		driver.get("https://www.amazon.in");
		Thread.sleep(3000);
	//	WebElement e1=	driver.findElement(By.xpath("(//input)[5]"));
		WebElement e1=	driver.findElement(By.xpath("//span[text()='Fresh']"));

		e1.click();
		
		
	}
}