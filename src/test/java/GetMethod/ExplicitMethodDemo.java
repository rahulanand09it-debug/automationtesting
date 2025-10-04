package GetMethod;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.FluentWait;

public class ExplicitMethodDemo {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver=new ChromeDriver();
		
		//WebDriverWait mywait=new WebDriverWait(driver,Duration.ofSeconds(10));
		
		Wait<WebDriver> mywait=new FluentWait<WebDriver>(driver)
				.withTimeout(Duration.ofSeconds(30))
				.pollingEvery(Duration.ofSeconds(5))
				.ignoring(NoSuchElementExecption.class);
		
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		
		//WebElement txtuser=mywait.until(ExceptedConditions.visibilityofElementLocated(By.xpath("//input[@laceholder='Username']")));
		//txtuser.sendKeys("Admin");

	}

}
