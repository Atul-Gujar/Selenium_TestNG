package selenium_not_part_of_package;

import java.net.HttpURLConnection;
import java.net.URL;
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

public class Broken_Working_Links {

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
	public void working_links()
	{
		JavascriptExecutor js = (JavascriptExecutor) driver;
		WebElement element = driver.findElement(By.xpath("//h4[normalize-space()='Laptop Links']"));
		js.executeScript("arguments[0].scrollIntoView();",element);
		
		List<WebElement> links=driver.findElements(By.xpath("//div[@id='laptops']//a"));
		for (WebElement link : links) {
            String url = link.getAttribute("href");

            if (url == null || url.isEmpty()) {
                System.out.println("URL is either not configured for anchor tag or it is empty");
                continue;
            }

            try {
                // 3. Send HTTP request and get response code
                HttpURLConnection connection = (HttpURLConnection)(new URL(url).openConnection());
                connection.setRequestMethod("HEAD");
                connection.connect();

                int responseCode = connection.getResponseCode();

                if (responseCode >= 400) {
                    System.out.println("❌ Broken link: " + url + " | Status Code: " + responseCode);
                } else {
                    System.out.println("✅ Valid link: " + url + " | Status Code: " + responseCode);
                }

            } catch (Exception e) {
                System.out.println("⚠️ Exception for URL: " + url + " | Message: " + e.getMessage());
            }
        }
		
	}
	
	@Test(priority = 2)
	public void broken_links_testing() {
		List<WebElement> links = driver.findElements(By.xpath("//div[@id='broken-links']//a"));
		
		for (WebElement link : links) {
            String url = link.getAttribute("href");

            if (url == null || url.isEmpty()) {
                System.out.println("URL is either not configured for anchor tag or it is empty");
                continue;
            }

            try {
                // 3. Send HTTP request and get response code
                HttpURLConnection connection = (HttpURLConnection)(new URL(url).openConnection());
                connection.setRequestMethod("HEAD");
                connection.connect();

                int responseCode = connection.getResponseCode();

                if (responseCode >= 400) {
                    System.out.println("❌ Broken link: " + url + " | Status Code: " + responseCode);
                } else {
                    System.out.println("✅ Valid link: " + url + " | Status Code: " + responseCode);
                }

            } catch (Exception e) {
                System.out.println("⚠️ Exception for URL: " + url + " | Message: " + e.getMessage());
            }
        }
	}
	
	@Test(priority = 3)
	public void footer_link_checking()
	{
		List<WebElement> footer_links = driver.findElements(By.xpath("//div[@id='PageList1']//ul//li//a"));
		for(WebElement footer_link : footer_links)
		{
			String url = footer_link.getAttribute("href");

            if (url == null || url.isEmpty()) {
                System.out.println("URL is either not configured for anchor tag or it is empty");
                continue;
            }

            try {
                // 3. Send HTTP request and get response code
                HttpURLConnection connection = (HttpURLConnection)(new URL(url).openConnection());
                connection.setRequestMethod("HEAD");
                connection.connect();

                int responseCode = connection.getResponseCode();

                if (responseCode >= 400) {
                    System.out.println("❌ Broken link: " + url + " | Status Code: " + responseCode);
                } else {
                    System.out.println("✅ Valid link: " + url + " | Status Code: " + responseCode);
                }

            } catch (Exception e) {
                System.out.println("⚠️ Exception for URL: " + url + " | Message: " + e.getMessage());
            }
		}
	}
	
	@AfterClass
	public void tearDown()
	{
		 driver.quit();
	}	
}
