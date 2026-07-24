package module4;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class JSAMTagname 
{
	public static void main(String[] args) throws InterruptedException 
	{
		ChromeDriver driver=new ChromeDriver();		
		driver.get("file:///C:/Users/MKT/Desktop/learningHTML1.html");
		Thread.sleep(3000);
		WebElement search=	driver.findElement(By.tagName("a"));
		search.click();
	

		
	}
}