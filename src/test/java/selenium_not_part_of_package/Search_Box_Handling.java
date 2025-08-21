package selenium_not_part_of_package;

import java.time.Duration;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Search_Box_Handling {
	
	WebDriver driver;
	
	@BeforeClass
	public void setup()
	{
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://testautomationpractice.blogspot.com/");
	}
	
	@Test(priority = 1)
	public void search_box_handling()
	{
		driver.findElement(By.xpath("//input[@id='Wikipedia1_wikipedia-search-input']")).sendKeys("Atul");
		driver.findElement(By.xpath("//input[@type='submit']")).click();
		List<WebElement> search_results=driver.findElements(By.xpath("//div[@id='Wikipedia1_wikipedia-search-results']//div//a"));
		
		for(WebElement search_result : search_results)
		{
			System.out.println(search_result.getText());
			if(search_result.getText().equalsIgnoreCase("Atul"))
			{
				Assert.assertTrue(true);
			}
		}
		
		//handling more section for search results
		
		driver.findElement(By.xpath("//a[normalize-space()='More »']")).click();
		
		String parent_window = driver.getWindowHandle();
		
		Set<String> window_handles = driver.getWindowHandles();
		
		for (String window: window_handles)
		{
			if(!window.equalsIgnoreCase(parent_window))
			{
				driver.switchTo().window(window);
				List<WebElement> search_strings = driver.findElements(By.xpath("//ul[@class='mw-search-results']//li//div//div//div//a"));
				for(WebElement serach_string : search_strings)
				{
					System.out.println(serach_string.getText());
				}
				driver.close();
			}
		}
		
		driver.switchTo().window(parent_window);
				
	}
	
	@Test(priority = 2)
	public void dynamic_button_handling()
	{
		WebElement btn =driver.findElement(By.xpath("//button[normalize-space()='START']"));
		btn.click();
		if(btn.getText().equalsIgnoreCase("STOP"))
		{
			Assert.assertTrue(true);
		}
		
	}
	
	@AfterClass
	public void tearDown()
	{
		//driver.quit();
	}

}
