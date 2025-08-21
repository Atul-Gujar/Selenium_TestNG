package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage {

	public LoginPage(WebDriver driver) {
		super(driver);
			}

	@FindBy(xpath = "//input[@id='input-email']")
	WebElement email;
	
	@FindBy(xpath = "//input[@id='input-password']")
	WebElement pass;
	
	@FindBy(xpath = "//input[@value='Login']")
	WebElement login_btn;
	
	public void enter_email(String eml)
	{
		email.sendKeys(eml);
	}
	
	public void enter_password(String pas)
	{
		pass.sendKeys(pas);
	}
	
	public void click_login_btn()
	{
		login_btn.click();
	}
}
