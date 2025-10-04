package DemoAuto;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


public class WebDemo {

	public void login_chrome() throws InterruptedException  {

		WebDriver driver = new ChromeDriver();

		driver.get("https://demo.nopcommerce.com/");

		driver.manage().window().maximize();

		WebElement username = driver.findElement(By.id("small-searchterms"));

		username.sendKeys("Laptop");

		Thread.sleep(1000);


		driver.findElement(By.className("button-1 search-box-button")).click();

		//Thread.sleep(3000);
		//driver.close();

	

	}

}
