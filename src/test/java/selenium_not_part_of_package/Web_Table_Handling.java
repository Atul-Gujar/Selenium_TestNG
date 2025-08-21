package selenium_not_part_of_package;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Web_Table_Handling {
	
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
	public void static_web_table_handling()
	{
		JavascriptExecutor js = (JavascriptExecutor) driver;
		WebElement element = driver.findElement(By.xpath("//h2[normalize-space()='Static Web Table']"));
		js.executeScript("arguments[0].scrollIntoView();",element);
		
		List<WebElement> rows = driver.findElements(By.xpath("//table[@name='BookTable']//tbody//tr"));
		
		int i=1;
		for(WebElement row : rows)
		{
			List<WebElement> cols = row.findElements(By.xpath("//table[@name='BookTable']//tbody//tr["+i+"]//td"));
			for(WebElement col : cols)
			{
				System.out.print(col.getText()+"     ");
			}
			System.out.println();
			i++;
		}
	}
	
	@Test(priority = 2)
	public void dynamic_table_handling() {
		String cpu_load_chrome_process;
		String memory_size_firefox_process;
		String network_speed_of_chrome_process;
		String disk_space_of_firefox_process;
		int disk_pos=0,cpu_pos=0,mem_pos=0,net_pos=0;
		
		int header_columns = driver.findElements(By.xpath("//table[@id='taskTable']//thead//tr//th")).size();
		
		for(int i=1; i<=header_columns; i++)
		{
			String header = driver.findElement(By.xpath("//table[@id='taskTable']//thead//tr//th["+i+"]")).getText().trim();
			if(header.equalsIgnoreCase("Disk (MB/s)"))
			{
				disk_pos=i;
			}
			else if(header.equalsIgnoreCase("Memory (MB)"))
			{
				mem_pos=i;
			}
			else if(header.equalsIgnoreCase("CPU (%)"))
			{
				cpu_pos=i; 
				System.out.println("***** "+cpu_pos);
			}
			else if(header.equalsIgnoreCase("Network (Mbps)"))
			{
				net_pos=i;
			}
			else
			{
				continue;
			}
		}
		
		int row = driver.findElements(By.xpath("//table[@id='taskTable']//tbody//tr")).size();
		int col = driver.findElements(By.xpath("//table[@id='taskTable']//tbody//tr[1]//td")).size();
		
		for(int i=1;i<=row;i++)
		{
			for (int j=1;j<=col;j++)
			{
				WebElement element = driver.findElement(By.xpath("//table[@id='taskTable']//tbody//tr["+i+"]//td["+j+"]"));
				if(element.getText().equalsIgnoreCase("Chrome"))
				{
					System.out.println("****** "+element.getText());
					cpu_load_chrome_process = driver.findElement(By.xpath("//table[@id='taskTable']//tbody//tr["+i+"]//td["+cpu_pos+"]")).getText().trim();
					System.out.println("******* "+cpu_load_chrome_process);
					String result_cpu_load_chrome_process = driver.findElement(By.xpath("//strong[@class='chrome-cpu']")).getText().trim();
					System.out.println("****** "+result_cpu_load_chrome_process);
					Assert.assertEquals(cpu_load_chrome_process, result_cpu_load_chrome_process);
					break;
				}
				else if(element.getText().equalsIgnoreCase("Firefox"))
				{
					memory_size_firefox_process = driver.findElement(By.xpath("//table[@id='taskTable']//tbody//tr["+i+"]//td["+mem_pos+"]")).getText().trim();
					String result_memory_firefox_process = driver.findElement(By.xpath("//strong[@class='firefox-memory']")).getText().trim();
					Assert.assertEquals(result_memory_firefox_process, memory_size_firefox_process);
					break;
				}
			}
		}
	}
	
	@Test(priority = 3)
	public void pagination_table_handling()
	{
		JavascriptExecutor js = (JavascriptExecutor) driver;
		WebElement element = driver.findElement(By.xpath("//h2[normalize-space()='Pagination Web Table']"));
		js.executeScript("arguments[0].scrollIntoView();",element);
		int row = driver.findElements(By.xpath("//table[@id='productTable']//tbody//tr")).size();
		int col = driver.findElements(By.xpath("//table[@id='productTable']//tbody//tr[1]//td")).size();
		
		for(int i=1; i<=row; i++)
		{
			for(int j=1; j<=col; j++)
			{
				String name = driver.findElement(By.xpath("//table[@id='productTable']//tbody//tr["+i+"]//td["+j+"]")).getText().trim();
				if(name.equalsIgnoreCase("Smartwatch"))
				{
					driver.findElement(By.xpath("//table[@id='productTable']//tbody//tr["+i+"]//td[4]//input")).click();
					break;
				}
			}
		}
		
		driver.findElement(By.xpath("//ul[@id='pagination']//li[2]")).click();
		
		for(int i=1; i<=row; i++)
		{
			for(int j=1; j<=col; j++)
			{
				String name = driver.findElement(By.xpath("//table[@id='productTable']//tbody//tr["+i+"]//td["+j+"]")).getText().trim();
				if(name.equalsIgnoreCase("Action Camera"))
				{
					driver.findElement(By.xpath("//table[@id='productTable']//tbody//tr["+i+"]//td[4]//input")).click();
					break;
				}
			}
		}
	}
	
	@AfterClass
	public void tearDown()
	{
		//driver.quit();
	}

}
