package selenium_not_part_of_package;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Waits_In_Selenium {
	
	WebDriver driver;
	
	@BeforeClass
	public void setup()
	{
	      driver = new ChromeDriver();
	      driver.manage().deleteAllCookies();
	      driver.manage().window().maximize();
	      driver.get("https://demoqa.com/elements");
	}
	
	/*
	 * @Test public void implicit_wait() {
	 * driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	 * driver.findElement(By.xpath("//span[normalize-space()='Text Box']")).click();
	 * }
	 */
	
		/*
	 * @Test public void explicit_wait() { WebDriverWait wait = new
	 * WebDriverWait(driver, Duration.ofSeconds(10)); WebElement ele =
	 * driver.findElement(By.xpath("//span[normalize-space()='Text Box']"));
	 * wait.until(ExpectedConditions.visibilityOf(ele)); ele.click(); }
	 */
	
	@Test
	public void fluent_wait()
	{
		
		Wait<WebDriver> wait = new FluentWait<>(driver)
			    .withTimeout(Duration.ofSeconds(20))         // Max wait time
			    .pollingEvery(Duration.ofSeconds(2))         // Check every 2 seconds
			    .ignoring(NoSuchElementException.class);     // Ignore this exception
		
		WebElement ele = driver.findElement(By.xpath("//span[normalize-space()='Text Box']"));
		wait.until(ExpectedConditions.visibilityOf(ele));
		ele.click();
		
	}
	
	@AfterClass
	public void tearDown()
	{
		//driver.quit();
	}

}
