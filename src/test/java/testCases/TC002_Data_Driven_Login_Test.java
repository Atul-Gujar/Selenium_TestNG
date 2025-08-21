package testCases;

import static org.testng.Assert.assertTrue;

import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import utilities.DataProviders;

public class TC002_Data_Driven_Login_Test extends BaseClass{
	
	
	
	@Test(dataProvider = "LoginData", dataProviderClass = DataProviders.class, groups = "DataDriven")
	public void test_Login_DDT(String username,String password,String res)
	{
		
		// home page
		try {	
			
		HomePage hp = new HomePage(driver);
	    hp.click_my_account_link();
	    hp.click_login_link();
				
		
		// login page
			
		LoginPage lp = new LoginPage(driver);
		lp.enter_email(username);
		lp.enter_password(password);
		lp.click_login_btn();
		
		// my account page
		MyAccountPage mp = new MyAccountPage(driver);
		boolean target = mp.my_account_heading_exists();
		if(res.equalsIgnoreCase("valid"))
		{
			if(target)
			{
				mp.click_logout_btn();
				assertTrue(true);
			}
			else
			{
				assertTrue(false);
			}
		}
		
		if(res.equalsIgnoreCase("invalid"))
		{
			System.out.println("hello");
			if(target)
			{
				mp.click_logout_btn();
				assertTrue(false);
			}
			else
			{
				assertTrue(true);
			}

		}
	
	}catch(Exception e)
		{
		//Assert.fail();
		//e.printStackTrace();
		}
}
}
