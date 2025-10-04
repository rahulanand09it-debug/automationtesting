package DemoXpath;

import org.openqa.selenium.By;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class StoreDemo {

	public static void main(String[] args) throws InterruptedException {


		WebDriver driver = new ChromeDriver();
		driver.get("https://www.demoblaze.com/index.html");
		driver.manage().window().maximize();
		//Thread.sleep(1000);
		
		driver.findElement(By.linkText("prod.html?idp_=1")).click();
		Thread.sleep(2000);

	}

}
