package selenium_not_part_of_package;

import java.time.Duration;
import java.util.Iterator;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Finding_All_Links_In_Page {
	WebDriver driver;
	
	@BeforeClass
	public void setup()
	{
		driver = new ChromeDriver();
		driver.manage().deleteAllCookies();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://tutorialsninja.com/demo/index.php?route=account/login");
	}
	
	@Test
	public void find_all_links()
	{
		try {
		List<WebElement> links = driver.findElements(By.tagName("a"));
		System.out.println(links.size());
				
		for(WebElement link : links)
		{
			System.out.println(link.getText()+"    "+link.getAttribute("href"));
		}
		
		/*Iterator<WebElement> itr = links.iterator();
		 while(itr.hasNext())
		{
			if(itr.next().getText().trim()==null || itr.next().getText().trim()=="")
			{
				System.out.println(itr.next().getAttribute("href"));
			}
			else
			{
			System.out.println(itr.next().getText()+"    "+itr.next().getAttribute("href"));
			}
		}*/	
		
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	
	@AfterClass
	public void tearDown()
	{
		driver.quit();
	}

}
