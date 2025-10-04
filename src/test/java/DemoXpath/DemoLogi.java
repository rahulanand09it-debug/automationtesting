package DemoXpath;

import org.openqa.selenium.By;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.openqa.selenium.chrome.ChromeDriver;

public class DemoLogi {

	WebDriver driver = new ChromeDriver();
	
	@BeforeMethod
    public void setup() 
	{
        
		
		driver.manage().window().maximize();
		driver.get("https://www.saucedemo.com/");
		
    }

    @Test
    public void Login() 
    {
        driver.findElement(By.name("user-name")).sendKeys("standard_user");
        driver.findElement(By.name("password")).sendKeys("secret_sauce");
    	driver.findElement(By.name("login-button")).click();
    }

    @AfterMethod
    public void tearDown() {
       driver.close();
    }

}
