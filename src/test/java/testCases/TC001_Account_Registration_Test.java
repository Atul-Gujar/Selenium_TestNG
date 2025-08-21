package testCases;

import static org.testng.Assert.assertEquals;

import java.time.Duration;

import org.apache.commons.lang3.RandomStringUtils;
import org.apache.commons.lang3.RandomUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import pageObjects.AccountRegisterPage;
import pageObjects.HomePage;

public class TC001_Account_Registration_Test extends BaseClass {
    @Test(groups = {"Regression","Sanity"})
    public void verify_Account_Registration()
    {
    	logger.info("Test case started");
    	
    	try {
    	HomePage hp = new HomePage(driver);
    	hp.click_my_account_link();
    	hp.click_register_link();
    	
    	AccountRegisterPage ar = new AccountRegisterPage(driver);
    	
    	ar.setFirstName(randomString().toUpperCase());
    	ar.setLastName(randomString().toUpperCase());
    	ar.setEmail(randomString()+"@gmail.com");
    	ar.setTelephone(randomNumber());
    	String pass = randomAlphaNumeric();
    	ar.setPassword(pass);
    	ar.setConfirmPassword(pass);
    	ar.click_Subscribe();
    	ar.click_agree();
    	ar.click_continue();
    	logger.info("clicked on continue button");
    
    	String msg = ar.getmsg();
    	assertEquals(msg,"Your Account Has Been Created!");
    	}
    	catch(Exception e)
    	{
    		logger.error("Test failed");
    		logger.debug("Debug logs");
    		Assert.fail();
    	}
    }
    
    
}
