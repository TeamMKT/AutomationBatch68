package module4;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class GTMWebsite_AutomateMe 
{
	public static void main(String[] args) throws InterruptedException 
	{
		ChromeDriver driver=new ChromeDriver();		
		driver.get("https://grotechminds.com/registeration-form/");
		Thread.sleep(3000);
		WebElement gender=	driver.findElement(By.xpath("//select[@id='gender']"));
		
		Select s1=new Select(gender);
	//	s1.selectByIndex(2);
	//	s1.selectByValue("male");
		s1.selectByVisibleText("Female");

		
	}
}