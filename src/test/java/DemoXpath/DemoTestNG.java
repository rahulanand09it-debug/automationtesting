package DemoXpath;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


import java.awt.Robot;
import java.awt.Rectangle;
import java.awt.Toolkit;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;
import java.io.File;

public class DemoTestNG 

{
	public static void main(String[] args) throws Exception {
		WebDriver driver = new ChromeDriver();
		driver.get("https://demoblaze.com/");
		driver.manage().window().maximize();
		//ScreenshotUtil screenshotUtil = new ScreenshotUtil();

		Thread.sleep(3000);
		//screenshotUtil.takeScreenshot(driver, "E:\\Selenium with java\\Screenshots1\\httpsdemoblaze.com", "Open_page");

		WebElement prod = driver.findElement(By.linkText("Samsung galaxy s6"));
		prod.click();
		Thread.sleep(3000);
		//screenshotUtil.takeScreenshot(driver, "E:\\Selenium with java\\Screenshots1\\httpsdemoblaze.com","Go_to_second page");

		// Click Add to cart
		driver.findElement(By.xpath("//a[text()='Add to cart']")).click();
		Thread.sleep(2000); // wait for alert to appear
		
		//AlertScreenshot alertScreenshot = new AlertScreenshot();
		//alertScreenshot.takeAlertcreenShot(driver, "E:\\Selenium with java\\Screenshots1\\httpsdemoblaze.com","alertScreenshot");
		
		// Handle the alert
		Alert alert = driver.switchTo().alert();
		System.out.println("Alert Text: " + alert.getText());
		alert.accept(); // click OK

		driver.quit();
	}
	
}
