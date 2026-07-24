package module4;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AmazonLogin 
{
	public static void main(String[] args) throws InterruptedException 
	{
		ChromeDriver driver=new ChromeDriver();		
		driver.get("https://www.amazon.in/ap/signin?openid.return_to=https%3A%2F%2Fwww.amazon.in%2F%3F%26tag%3Dgooghydrabk1-21%26ref%3Dnav_signin%26adgrpid%3D155259813593%26hvpone%3D%26hvptwo%3D%26hvadid%3D815461296140%26hvpos%3D%26hvnetw%3Dg%26hvrand%3D12229713398973376862%26hvqmt%3De%26hvdev%3Dc%26hvdvcmdl%3D%26hvlocint%3D%26hvlocphy%3D9062044%26hvtargid%3Dkwd-64107830%26hydadcr%3D14452_2462829%26mcid%3De9c68a2d0f333bcaacd29ec00843c329%26hvocijid%3D12229713398973376862--%26hvexpln%3Dnav%26gad_source%3D1&openid.identity=http%3A%2F%2Fspecs.openid.net%2Fauth%2F2.0%2Fidentifier_select&openid.assoc_handle=inflex&openid.mode=checkid_setup&openid.claimed_id=http%3A%2F%2Fspecs.openid.net%2Fauth%2F2.0%2Fidentifier_select&openid.ns=http%3A%2F%2Fspecs.openid.net%2Fauth%2F2.0");
		Thread.sleep(3000);
		WebElement emailid=	driver.findElement(By.name("email"));
		emailid.sendKeys("stbymkt@gmail.com");
		Thread.sleep(3000);

		WebElement continueButton=	driver.findElement(By.id("continue"));
		continueButton.click();
		Thread.sleep(3000);

		WebElement password=	driver.findElement(By.name("password"));
		password.sendKeys("aniudchh8656yh");
		Thread.sleep(3000);

		WebElement signinButton=	driver.findElement(By.id("signInSubmit"));
		signinButton.click();
		
	}
}