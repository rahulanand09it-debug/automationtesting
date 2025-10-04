package TESTNG;

import org.openqa.selenium.By;

import org.openqa.selenium.WebDriver;


public class Saucedemo 
{
	
	

    


public void login(WebDriver driver) 
{
	
	
	//driver = new ChromeDriver();
	driver.get("https://www.saucedemo.com/");
	driver.manage().window().maximize();
	driver.findElement(By.name("user-name")).sendKeys("standard_user");
	driver.findElement(By.name("password")).sendKeys("secret_sauce");
	driver.findElement(By.name("login-button")).click();

}



	
}
