package selenium_not_part_of_package;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

/* Selenium Manager automatically downloads the correct browser drivers (like chromedriver, geckodriver, etc.) when you run your tests.

It works across Chrome, Firefox, and Edge.

You don’t need to manually set driver paths like before. */

public class WebDriverLaunch {

	public WebDriver driver;
	
	@BeforeClass
	public void setup()
	{
		try {
		driver = new ChromeDriver();
		driver.manage().deleteAllCookies();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS);
		
		driver.get("https://tutorialsninja.com/demo/");
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	
	@Test
	public void basics_of_selenium()
	{
		try {
		System.out.println(driver.getCurrentUrl());
		System.out.println(driver.getTitle());
		System.out.println(driver.getPageSource());
		driver.findElement(By.xpath("//a[normalize-space()='Desktops']")).click();
		driver.findElement(By.xpath("//a[normalize-space()='PC (0)']")).click();
		driver.navigate().to("https://tutorialsninja.com/demo/index.php?route=account/login");
		driver.navigate().back();
		System.out.println(driver.getTitle());
		driver.navigate().forward();
		System.out.println(driver.getTitle());
		driver.navigate().refresh();
		System.out.println(driver.getTitle());
		System.out.println(driver.findElement(By.xpath("//h2[normalize-space()='New Customer']")).getClass());
		System.out.println(driver.findElement(By.xpath("//h2[normalize-space()='New Customer']")).getText());
		System.out.println(driver.findElement(By.xpath("//h2[normalize-space()='New Customer']")).getTagName());
		System.out.println(driver.findElement(By.xpath("//h2[normalize-space()='New Customer']")).getLocation());
		System.out.println(driver.findElement(By.xpath("//a[normalize-space()='Continue']")).getAttribute("href"));
		System.out.println(driver.findElement(By.xpath("//a[normalize-space()='Continue']")).getRect());
		System.out.println(driver.findElement(By.xpath("//input[@id='input-email']")).isDisplayed());
		System.out.println(driver.findElement(By.xpath("//input[@id='input-email']")).isEnabled());
		driver.findElement(By.xpath("//input[@id='input-email']")).sendKeys("Atul");
		driver.findElement(By.xpath("//input[@id='input-password']")).sendKeys("abcd");
		driver.findElement(By.xpath("//input[@value='Login']")).click();
		}
		catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	@AfterClass
	public void tearDown()
	{
		driver.quit();
		//driver.close();
	}

}
