package DemoXpath;

import java.util.ArrayList;

import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WindowHandle {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();

		driver.get("https://the-internet.herokuapp.com/windows");

		driver.manage().window().maximize();

		Thread.sleep(3000);

//		String wimdowid = driver.getWindowHandle();
//		System.out.println(wimdowid);

		driver.findElement(By.linkText("Click Here")).click();
		Thread.sleep(3000);

		Set<String> windoid = driver.getWindowHandles();

		List<String> windowlist = new ArrayList<String>(windoid);

		String pwindow = windowlist.get(0);

		String cwindow = windowlist.get(1);

		driver.switchTo().window(pwindow);
		Thread.sleep(3000);
		driver.switchTo().window(cwindow);

		Thread.sleep(3000);
		driver.quit();

	

	}

}
