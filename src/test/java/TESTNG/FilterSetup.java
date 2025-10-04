package TESTNG;


	import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.Select;
	import org.openqa.selenium.support.ui.WebDriverWait;
	import org.openqa.selenium.support.ui.ExpectedConditions;
	import org.testng.annotations.AfterMethod;
	import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

	import java.time.Duration;

	public class FilterSetup {
		WebDriver driver;
		Saucedemo login;
		@BeforeTest
	    public void setup() 
		{
	        driver = new EdgeDriver();
	        

	        login = new Saucedemo();
	        login.login(driver); 

		}
	    
	    @Test(priority =1)
	    public void ZtoAFilter() throws InterruptedException {
	        WebElement sortDropdown = driver.findElement(By.xpath("//select[@class='product_sort_container']"));
	        Select select = new Select(sortDropdown);
	        select.selectByValue("za");
	        Thread.sleep(4000);
	        WebElement sortDropdown2 = driver.findElement(By.xpath("//select[@class='product_sort_container']"));
	        Select select1 = new Select(sortDropdown2);
	        select1.selectByValue("lohi");
	        Thread.sleep(4000);
	        WebElement sortDropdown3 = driver.findElement(By.xpath("//select[@class='product_sort_container']"));
	        Select select2 = new Select(sortDropdown3);
	        select2.selectByValue("hilo");
	        Thread.sleep(4000);
	    }
	    

	    @AfterMethod
	    public void teardown() {
	        if (driver != null) {
	            driver.quit();
	        }
	    }
	}

