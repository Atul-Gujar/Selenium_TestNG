package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;

public class TC003_Login extends BaseClass{

	@Test(groups = "Sanity")
	public void login_test() {
	try {
	HomePage hp = new HomePage(driver);
    hp.click_my_account_link();
    hp.click_login_link();
			
	
	// login page
		
	LoginPage lp = new LoginPage(driver);
	lp.enter_email("abcvfg@gmail1.com");
	lp.enter_password("abcdefgh");
	lp.click_login_btn();
	
	// my account page
	MyAccountPage mp = new MyAccountPage(driver);
	boolean target = mp.my_account_heading_exists();
	
	if(target)
	{
		mp.click_logout_btn();
		Assert.assertTrue(true);
	}
	else
	{
		Assert.assertTrue(false);
	}
	
	}
	catch(Exception e)
	{
		e.printStackTrace();
		Assert.fail();
	}
}
}
