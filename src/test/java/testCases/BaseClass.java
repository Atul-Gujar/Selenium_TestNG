package testCases;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.io.Reader;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.apache.commons.lang3.RandomStringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.Platform;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

import com.beust.jcommander.Parameter;

import lombok.Builder.Default;

public class BaseClass {

	public static WebDriver driver;
	public Logger logger;
	public Properties prop;
	
	@BeforeClass(groups = {"Regression","Sanity","DataDriven"})
	@Parameters({"os","browser"})
    public void setup(String os, String browser) throws IOException
    {
		//loading properties file
		FileReader file = new FileReader(".//src//test//resources//config.properties");
	    prop = new Properties();
		prop.load(file);
		
		//creating logger
		logger = LogManager.getLogger(this.getClass());
		
		if(prop.getProperty("execution_env").equalsIgnoreCase("remote"))
		{
			DesiredCapabilities capabilities = new DesiredCapabilities();
			
			//os
			
			if(os.equalsIgnoreCase("windows"))
			{
				capabilities.setPlatform(Platform.WIN11);
			}
			else if(os.equalsIgnoreCase("mac"))
			{
				capabilities.setPlatform(Platform.MAC);
			}
			else if(os.equalsIgnoreCase("Linux"))
			{
				capabilities.setPlatform(Platform.LINUX);
			}
			else
			{
				System.out.println("No matching os found");
				return;
			}
			
			// browser
			switch (browser.toLowerCase()) {
			
			case "chrome" : capabilities.setBrowserName("chrome");
				            break;

			case "edge" : capabilities.setBrowserName("MicrosfotEdge");
				          break;
				          
			case "firefox" : capabilities.setBrowserName("firefox");
			               break;
			               
			default : System.out.println("Invalid browser name.."); 
			              return;
		}
			driver = new RemoteWebDriver(new URL("http://localhost:4444/wd/hub"),capabilities);
		}
		
		if(prop.getProperty("execution_env").equalsIgnoreCase("local"))
		{
		switch (browser.toLowerCase()) {
		
		case "chrome" : driver = new ChromeDriver();
			            break;

		case "edge" : driver = new EdgeDriver();
			          break;
			          
		case "firefox" : driver = new FirefoxDriver();
		               break;
		               
		default : System.out.println("Invalid browser name.."); 
		              return;
		}
		}
    	
		//driver = new ChromeDriver();
    	driver.manage().deleteAllCookies();
    	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

    	//driver.get("https://tutorialsninja.com/demo/");
    	driver.manage().window().maximize();
    	driver.get(prop.getProperty("appURL1"));
    }

    @AfterClass(groups = {"Regression","Sanity","DataDriven"})
    public void teardown()
    {
    	driver.quit();
    }
    
    public String captureScreen(String tname) throws IOException
    {
    	String timeStamp = new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss").format(new Date());
        File scrfile = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
        
        String targetFilePath =System.getProperty("user.dir")+"/screenshots/"+tname+"_"+timeStamp+".jpg";
        FileUtils.copyFile(scrfile, new File(targetFilePath));
        
        return targetFilePath;
    }
    
    public String randomString()
    {
    	return(RandomStringUtils.randomAlphabetic(6));
    	
    }
    
    public String randomNumber()
    {
    	return(RandomStringUtils.randomNumeric(6));
    	
    }
    
    public String randomAlphaNumeric()
    {
    	return(RandomStringUtils.randomAlphabetic(3)+"@"+RandomStringUtils.randomNumeric(4));
    	
    }
}
