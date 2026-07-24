package module4;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class AmazonDropdown2 
{
	public static void main(String[] args) throws InterruptedException 
	{
		ChromeDriver driver=new ChromeDriver();		
		driver.get("https://www.amazon.in");
		driver.manage().window().maximize();
		Thread.sleep(3000);
	//	WebElement e1=	driver.findElement(By.xpath("(//input)[5]"));
		WebElement e1=	driver.findElement(By.xpath("//select[@id='searchDropdownBox']"));
		Select s1=new Select(e1);
	//	s1.selectByIndex(5);
		s1.selectByValue("search-alias=audible");
		/*In Selenium we can handle it using Select Class:
Select s1=new Select(E1);
s1.SelectbyIndex
s1.SelectbyVisibletext
s1.Selectbyvalue

E1->WebElement for that componnet wish you hanlde it using dropdown concept
		 * 
		 */
		
	}
}