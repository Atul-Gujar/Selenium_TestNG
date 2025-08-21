package selenium_not_part_of_package;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class File_Upload {
	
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
	public void upload_single_file_without_tool()
	{
		JavascriptExecutor js = (JavascriptExecutor) driver;
		WebElement element = driver.findElement(By.xpath("//input[@id='singleFileInput']"));
		js.executeScript("arguments[0].scrollIntoView();",element);
		element.sendKeys("C:\\Users\\atulg\\OneDrive\\Desktop\\httpsgithub.comkantilalchandre2026S.txt");
	}
	
	@Test(priority = 2)
	public void upload_multiple_file_without_tool()
	{
		driver.findElement(By.xpath("//input[@id='multipleFilesInput']")).sendKeys("C:\\Users\\atulg\\OneDrive\\Desktop\\httpsgithub.comkantilalchandre2026S.txt\nC:\\Users\\atulg\\OneDrive\\Desktop\\test1.txt");
	}
	
	@Test(priority = 3)
	public void upload_file_shadow_dom()
	{
		JavascriptExecutor js = (JavascriptExecutor) driver;
		WebElement element = driver.findElement(By.xpath("//h2[normalize-space()='ShadowDOM']"));
		js.executeScript("arguments[0].scrollIntoView();",element);
				
		// Step 1: Get outer shadow host
		WebElement outerHost = driver.findElement(By.xpath("//div[@id='shadow_host']"));
		// WebElement outerShadowRoot = (WebElement) js.executeScript("return arguments[0].shadowRoot", outerHost);
		
		// Step 2: Get inner shadow host inside outer shadow root
		//WebElement innerHost = outerShadowRoot.findElement(By.cssSelector("#nested_shadow_host"));
		//WebElement innerShadowRoot = (WebElement) js.executeScript("return arguments[0].shadowRoot", innerHost);
		

        // Step 3: Get the final element inside inner shadow root
		//WebElement target = innerShadowRoot.findElement(By.cssSelector("input[type='text']"));
		//target.sendKeys("Abcd");
		
		//WebElement target = outerShadowRoot.findElement(By.cssSelector("a[href='https://www.pavantestingtools.com/']"));
		//target.sendKeys("Abcd");
		//target.click();
		
		 // Step 2: Get shadow root using native method (Selenium 4.21+)
        SearchContext shadowRoot = outerHost.getShadowRoot();

        // Step 3: Find input[type='file'] inside the shadow DOM
        WebElement target = shadowRoot.findElement(By.cssSelector("input[type='text']"));
        target.sendKeys("Abcd");
        
        shadowRoot.findElement(By.cssSelector("input[type='checkbox']")).click();
        shadowRoot.findElement(By.cssSelector("input[type='file']")).sendKeys("C:\\\\Users\\\\atulg\\\\OneDrive\\\\Desktop\\\\httpsgithub.comkantilalchandre2026S.txt");
	}
	
	@AfterClass
	public void tearDown()
	{
		//driver.quit();
	}

}
