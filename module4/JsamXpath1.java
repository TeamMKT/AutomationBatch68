package module4;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class JsamXpath1 
{
	public static void main(String[] args) throws InterruptedException 
	{
		ChromeDriver driver=new ChromeDriver();		
		driver.get("file:///C:/Users/MKT/Desktop/learningHTML1.html");
			WebElement link=	driver.findElement(By.xpath("//a"));
		link.click();
	}
}