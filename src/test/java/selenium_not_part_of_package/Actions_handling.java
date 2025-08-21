package selenium_not_part_of_package;

import static org.testng.Assert.assertEquals;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Actions_handling {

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
	
	@Test
	public void actions_handling()
	{
		JavascriptExecutor js = (JavascriptExecutor) driver;
		WebElement element = driver.findElement(By.xpath("//button[normalize-space()='Point Me']"));
		js.executeScript("arguments[0].scrollIntoView();",element);

		Actions action = new Actions(driver);
		//action.scrollToElement(driver.findElement(By.xpath("//button[normalize-space()='Point Me']"))).build().perform();
		action.click(element).build().perform();
		String mob=driver.findElement(By.xpath("//div[@class='dropdown-content']/a[1]")).getText();
		assertEquals(mob, "Mobiles");
		
		WebElement element1= driver.findElement(By.xpath("//button[normalize-space()='Copy Text']"));
		//action.moveToElement(element1);
		action.doubleClick(element1).build().perform();
		String msg = driver.findElement(By.xpath("//input[@id='field2']")).getAttribute("value").trim();
		assertEquals(msg, "Hello World!");
		
		WebElement drag = driver.findElement(By.xpath("//div[@id='draggable']"));
		WebElement drop_here = driver.findElement(By.xpath("//div[@id='droppable']"));
		action.dragAndDrop(drag, drop_here).build().perform();
		
		WebElement slider = driver.findElement(By.xpath("//div[@id='HTML7']//span[1]"));
		js.executeScript("arguments[0].scrollIntoView();",slider);
		//Point p=driver.findElement(By.xpath("//div[@id='HTML7']//span[1]")).getLocation();
	    action.clickAndHold(slider).moveByOffset(100, 0).build().perform();
	}
	
	@AfterClass
	public void tearDown()
	{
		//driver.quit();
	}
}
