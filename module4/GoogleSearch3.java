package module4;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class GoogleSearch3 
{
	public static void main(String[] args) throws InterruptedException 
	{
		ChromeDriver driver=new ChromeDriver();
		Thread.sleep(2000);
		driver.get("https://www.google.com");
		Thread.sleep(2000);

		driver.findElement(By.xpath("//textarea")).sendKeys("India");
	
		
		
	}
}