package DemoAutomation;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Test1 {
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://demo.nopcommerce.com/");
		driver.manage().window().maximize();
		//driver.findElement(By.img("nopCommerce ")).sendKeys("MAC");
		//driver.findElement(By.linkText("Electronics")).click();
		//List<WebElement> headerLinks=driver.findElements(By.class());
		//System.out.println("total number of header linfs=" + headerLinks.size());
	//driver.findElement(By.cssSelector("input[placeholder='Search store']")).sendKeys("T-shirt");	;
	}

}
