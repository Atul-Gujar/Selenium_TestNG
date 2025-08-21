package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class MyAccountPage extends BasePage{
	
	public MyAccountPage(WebDriver driver) {
		super(driver);
	}
	
	@FindBy(xpath = "//h2[normalize-space()='My Account']")
	WebElement my_account_heading;
	
	@FindBy(xpath = "//a[@class='list-group-item'][normalize-space()='Logout']")
	WebElement logout_btn;
	
	public boolean my_account_heading_exists()
	{
		if(my_account_heading.isDisplayed())
		{
			return true;
		}
		else
		{
			return false;
		}
	}
	
	public void click_logout_btn()
	{
		logout_btn.click();
	}
	

}
