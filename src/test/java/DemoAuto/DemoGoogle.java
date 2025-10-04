package DemoAuto;
import org.openqa.selenium.By;


import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DemoGoogle {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.google.com/");
		driver.manage().window().maximize();
		driver.findElement(By.id("input"));
		Actions act = new Actions(driver);
		Thread.sleep(2000);
		act.sendKeys("laptop");
		act.sendKeys(Keys.ENTER	).perform();
		Thread.sleep(1000);
		driver.close();
		)
		
		
			

	}

}
