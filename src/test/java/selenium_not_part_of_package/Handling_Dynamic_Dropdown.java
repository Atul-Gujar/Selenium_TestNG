package selenium_not_part_of_package;

import static org.testng.Assert.assertTrue;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Handling_Dynamic_Dropdown {

	WebDriver driver;
	
	@BeforeClass
	public void setup()
	{
		driver = new ChromeDriver();
		driver.manage().deleteAllCookies();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://testautomationpractice.blogspot.com/");
	}
	
	@Test(priority = 1)
	public void select_drop_down_item()
	{
		JavascriptExecutor js = (JavascriptExecutor) driver;
		WebElement element = driver.findElement(By.xpath("//input[@id='comboBox']"));
		js.executeScript("arguments[0].scrollIntoView();",element);
		element.click();
		List<WebElement> items = driver.findElements(By.xpath("//div[@id='dropdown']//div"));
		for(WebElement item : items)
		{
			if(item.getText().equalsIgnoreCase("Item 53"))
			{
				item.click();
				break;
			}
		}
	}
	
	@Test(priority = 2)
	public void select_label()
	{
		List<WebElement> labels = driver.findElements(By.xpath("//div[@id='mobiles']//label"));
		for(WebElement label : labels)
		{
			if(label.getText().equalsIgnoreCase("Moto"))
				assertTrue(label.isDisplayed());
		}
	}
	
	
	@AfterClass
	public void tearDown()
	{
		//driver.quit();
	}
}
