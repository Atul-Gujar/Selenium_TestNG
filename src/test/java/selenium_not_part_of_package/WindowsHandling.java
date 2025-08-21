package selenium_not_part_of_package;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class WindowsHandling {
	
	WebDriver driver;
	
	@BeforeClass
	public void setup() {
		
		driver = new ChromeDriver();
		driver.manage().deleteAllCookies();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://testautomationpractice.blogspot.com/");
	}
	
	@Test
	public void tab_handling()
	{

		JavascriptExecutor js = (JavascriptExecutor) driver;
		WebElement element = driver.findElement(By.xpath("//button[normalize-space()='New Tab']"));
		js.executeScript("arguments[0].scrollIntoView();",element);
		element.click();
		String parent_window = driver.getWindowHandle();
		Set<String> window_handles = driver.getWindowHandles();
		for(String window : window_handles)
		{
			if(!window.equalsIgnoreCase(parent_window))
			{
				driver.switchTo().window(window);
				String heading = driver.findElement(By.xpath("//h1[normalize-space()='SDET-QA Blog']")).getText().trim();
				System.out.println(heading);
				Assert.assertEquals(heading, "SDET-QA Blog");
				driver.close();
				break;
			}
		}
		
		driver.switchTo().window(parent_window);
		System.out.println(driver.getTitle());
	}
	
	@Test
	public void window_handling()
	{
		driver.findElement(By.xpath("//button[@id='PopUp']")).click();
		String parent_window = driver.getWindowHandle();
		Set<String> window_handles = driver.getWindowHandles();
		for(String window : window_handles)
		{
			if(!window.equalsIgnoreCase(parent_window))
			{
				driver.switchTo().window(window);
				driver.manage().window().maximize();
				String title = driver.getTitle();
				System.out.println(title);
				if(title.equalsIgnoreCase("Selenium") || title.equalsIgnoreCase("Fast and reliable end-to-end testing for modern web apps | Playwright"))
				{
				Assert.assertTrue(true);
				driver.close();
				}
				else
				{
					Assert.assertTrue(false);
				}
			}
		}
		driver.switchTo().window(parent_window);
		System.out.println(driver.getTitle());
	}
	
	@AfterClass
	public void tearDown()
	{
		//driver.quit();
	}

}
