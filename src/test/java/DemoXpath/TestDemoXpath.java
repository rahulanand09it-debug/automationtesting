package DemoXpath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TestDemoXpath {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
     WebDriver driver=new ChromeDriver();
     driver.manage().window().maximize();
     driver.get("https://demo.nopcommerce.com/");
     
     //Xpath with single attribute
     //driver.findElement(By.xpath("//input[@id='small-searchterms']")).sendKeys("Laptops");
     //driver.findElement(By.xpath("//input[@id='small-searchterms'][@placeholder=\"Search store\"]")).sendKeys("Laptops");
    // driver.findElement(By.xpath("//input[@id='small-searchterms' and @placeholder='Search store']")).sendKeys("Laptops");
	//driver.findElement(By.xpath("//a[text()='Register']")).click();
     driver.findElement(By.xpath("//input[contains(@placeholder,\"Search\")]")).sendKeys("Laptops");
	}

}
