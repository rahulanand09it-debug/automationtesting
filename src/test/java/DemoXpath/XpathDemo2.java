package DemoXpath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.interactions.Actions;

public class XpathDemo2 {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://blazedemo.com/");
		driver.manage().window().maximize();
		
		WebElement ele = driver.findElement(By.name("fromPort"));
		
		Select drp = new Select(ele);
		drp.selectByValue("Portland");
		Thread.sleep(1000);
		
		WebElement ele2 = driver.findElement(By.name("toPort"));
		Select drp1 = new Select(ele2);
		drp1.selectByValue("Dublin");
		Thread.sleep(1000);
		
		driver.findElement(By.xpath("/html/body/div[3]/form/div/input")).click();
		
		driver.findElement(By.xpath("/html/body/div[2]/table/tbody/tr[1]/td[1]/input")).click()
;		
		driver.findElement(By.name("inputName")).sendKeys("Rahul Anand");
		driver.findElement(By.name("address")).sendKeys("Noida");
		driver.findElement(By.name("city")).sendKeys("Noida");
		driver.findElement(By.name("state")).sendKeys("UP");
		driver.findElement(By.name("zipCode")).sendKeys("266003");
		
		//WebElement ele3 = driver.findElement(By.name("cardType"));
		//Select drp2 = new Select(ele3);
		//drp2.selectByValue("Visa");
		
		driver.findElement(By.name("creditCardNumber")).sendKeys("556847862452");
		driver.findElement(By.name("creditCardMonth")).sendKeys("04");
		driver.findElement(By.name("creditCardYear")).sendKeys("2030");
		driver.findElement(By.name("nameOnCard")).sendKeys("Rahul Anand");
		driver.findElement(By.xpath("/html/body/div[2]/form/div[11]/div/input")).click();
		
		
		
		
			
	}

}
