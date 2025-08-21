package selenium_not_part_of_package;

import static org.testng.Assert.assertEquals;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class frames_handling {

	WebDriver driver;
	
	@BeforeClass
	public void setup()
	{
		driver = new ChromeDriver();
		driver.manage().deleteAllCookies();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demoqa.com/frames");
	}
	
	@Test
	public void handle_frames()
	{
		List<WebElement> frames = driver.findElements(By.tagName("iframe"));
		System.out.println(driver.findElements(By.tagName("iframe")).size());
		
		for(WebElement fram : frames)

		{
			if(fram.getAttribute("id").equalsIgnoreCase("frame1"))
			{
				driver.switchTo().frame(fram);
				System.out.println("in frame 1");
				String heading = driver.findElement(By.xpath("//h1[@id='sampleHeading']")).getText().trim();
				assertEquals(heading, "This is a sample page");
				driver.switchTo().defaultContent();
			}
			else if(fram.getAttribute("id").equalsIgnoreCase("frame2"))
			{
				driver.switchTo().frame(fram);
				System.out.println("in frame 2");
				String heading = driver.findElement(By.xpath("//h1[@id='sampleHeading']")).getText().trim();
				assertEquals(heading, "This is a sample page");
				driver.switchTo().defaultContent();
			}
			else
			{
				System.out.println("in main frame");
			}
		}
	}
	
	@AfterClass
	public void tearDown()
	{
		//driver.quit();
	}
}
