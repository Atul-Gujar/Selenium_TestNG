package selenium_not_part_of_package;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Handling_GUI_Elements {
	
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
	public void fill_form()
	{
		JavascriptExecutor js = (JavascriptExecutor) driver;
		WebElement element = driver.findElement(By.xpath("//a[normalize-space()='GUI Elements']"));
		js.executeScript("arguments[0].scrollIntoView();",element);
		
		driver.findElement(By.xpath("//input[@id='name']")).sendKeys("Atul");
		driver.findElement(By.xpath("//input[@id='email']")).sendKeys("abc@gmail.com");
		driver.findElement(By.xpath("//input[@id='phone']")).sendKeys("700000000");
		driver.findElement(By.xpath("//textarea[@id='textarea']")).sendKeys("satara is beautiful city");
		driver.findElement(By.xpath("//label[normalize-space()='Male']")).click();
		driver.findElement(By.xpath("//label[normalize-space()='Tuesday']")).click();
		
		WebElement ele = driver.findElement(By.xpath("//select[@id='country']"));
		Select sel = new Select(ele);
		//sel.selectByVisibleText("India");
		//sel.selectByValue("usa");
		sel.selectByIndex(4);
		
		WebElement ele1 = driver.findElement(By.xpath("//select[@id='colors']"));
		//js.executeScript("arguments[0].scrollIntoView();",ele1);
		Select sel1 = new Select(ele1);
		sel1.selectByValue("green");
		
		WebElement ele2 = driver.findElement(By.xpath("//select[@id='animals']"));
		Select sel2 = new Select(ele2);
		sel2.selectByVisibleText("Rabbit");
		
		driver.findElement(By.xpath("//input[@id='datepicker']")).click();
		
		for(int i=1; i<=2; i++)
		{
			driver.findElement(By.xpath("//span[@class='ui-icon ui-icon-circle-triangle-w']")).click();
		}
		
		driver.findElement(By.xpath("//a[normalize-space()='8']")).click();
		
		driver.findElement(By.xpath("//input[@id='txtDate']")).click();
		
		for(int i=1;i<=3;i++)
		{
			driver.findElement(By.xpath("//span[@class='ui-icon ui-icon-circle-triangle-e']")).click();
		}
	    driver.findElement(By.xpath("//a[normalize-space()='30']")).click();
	    
	    driver.findElement(By.xpath("//input[@id='start-date']")).sendKeys("10/05/2025");
	    
		driver.findElement(By.xpath("//input[@id='end-date']")).sendKeys("11/11/2025");
		
		driver.findElement(By.xpath("//button[@class='submit-btn']")).click();
		
		String txtmsg = driver.findElement(By.xpath("//div[@id='result']")).getText();
		
		Assert.assertEquals(txtmsg, "You selected a range of 37 days.");
}
	
	   
	
	@AfterClass
	public void tearDown()
	{
		//driver.quit();
	}
}
