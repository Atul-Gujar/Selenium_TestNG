package selenium_not_part_of_package;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Alerts_Handling {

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
	public void alert_validation() throws InterruptedException
	{
		driver.findElement(By.xpath("//button[@id='alertBtn']")).click();
		Thread.sleep(5);
		Alert alert = driver.switchTo().alert();
		alert.accept();
		Thread.sleep(5);
		driver.findElement(By.xpath("//button[@id='confirmBtn']")).click();
		Thread.sleep(10);
		driver.switchTo().alert().dismiss();
		Thread.sleep(10);
		driver.findElement(By.xpath("//button[@id='promptBtn']")).click();
		Thread.sleep(10);
		Alert alert1=driver.switchTo().alert();
		alert1.sendKeys("Atul");
		Thread.sleep(10);
		alert1.accept();
        String msg = driver.findElement(By.xpath("//p[@id='demo']")).getText().trim();
        Assert.assertEquals(msg, "Hello Atul! How are you today?");
	}
	
	@AfterClass
	public void tearDown()
	{
		//driver.quit();
	}
}
