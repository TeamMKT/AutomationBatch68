package module4;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class JsamXpath 
{
	public static void main(String[] args) throws InterruptedException 
	{
		ChromeDriver driver=new ChromeDriver();		
		driver.get("file:///C:/Users/MKT/Desktop/learningHTML1.html");
		Thread.sleep(3000);
		WebElement username=	driver.findElement(By.xpath("(/html/body/input)[1]"));
		username.sendKeys("Manish");
	
		WebElement boy=driver.findElement(By.xpath("((/html/body/form)[2]/input)[1]"));
		boy.click();
		
		
		WebElement link=	driver.findElement(By.xpath("/html/body/a"));
		link.click();
	}
}