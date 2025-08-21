package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;


public class HomePage extends BasePage{

	public HomePage(WebDriver driver)
	{
		super(driver);
	}

	@FindBy(xpath = "//a[@title=\"My Account\"]")
	WebElement my_account_link;

	@FindBy(xpath = "//a[normalize-space()=\"Register\"]")
	WebElement register_link;
	
	@FindBy(xpath = "//ul[@class='dropdown-menu dropdown-menu-right']//a[normalize-space()='Login']")
	WebElement login_link;

	public void click_my_account_link()
	{
		my_account_link.click();
	}

	public void click_register_link()
	{
		register_link.click();
	}
	
	public void click_login_link()
	{
		login_link.click();
	}
}
