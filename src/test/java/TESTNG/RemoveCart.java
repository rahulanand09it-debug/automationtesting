package TESTNG;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class RemoveCart 

{

	WebDriver driver;
	Saucedemo login;
	@BeforeTest
    public void setup() 
	{
        driver = new EdgeDriver();
        

        login = new Saucedemo();
        login.login(driver); 

	}
	@Test
	public void AddItemCart() throws InterruptedException {
		// Locate the element
		WebElement addToCartBtn = driver.findElement(By.name("add-to-cart-sauce-labs-backpack"));
		addToCartBtn.click();

		// Click on cart badge
		driver.findElement(By.xpath(
				"//a[@class='shopping_cart_link']/span[@class='shopping_cart_badge' and @data-test='shopping-cart-badge']"))
				.click();
		Thread.sleep(2000);
		driver.findElement(By.name("remove-sauce-labs-backpack")).click();
		Thread.sleep(2000);
		
	}
	
	@AfterMethod
	public void close()
	{
		driver.quit();
	}
}
