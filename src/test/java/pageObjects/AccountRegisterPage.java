package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AccountRegisterPage extends BasePage{

	public AccountRegisterPage(WebDriver driver) {

		super(driver);
	}

	@FindBy(xpath = "//input[@name='firstname']")
	WebElement firstname;

	@FindBy(xpath = "//input[@name='lastname']")
	WebElement lastname;

	@FindBy(xpath = "//input[@name='email']")
	WebElement email;

	@FindBy(xpath = "//input[@name='telephone']")
	WebElement telephone;

	@FindBy(xpath = "//input[@name='password']")
	WebElement password;

	@FindBy(xpath = "//input[@name='confirm']")
	WebElement confirmpassword;

	@FindBy(xpath = "//label[normalize-space()='Yes']")
	WebElement subscribe_yes;

	@FindBy(xpath = "//input[@name='agree']")
	WebElement agree_check_box;

	@FindBy(xpath = "//input[@value='Continue']")
	WebElement continue_btn;
	
	@FindBy(xpath = "//h1[normalize-space()='Your Account Has Been Created!']")
	WebElement msg_after_registration;

	public void setFirstName(String fname)
	{
		firstname.sendKeys(fname);
	}

	public void setLastName(String lname)
	{
		lastname.sendKeys(lname);
	}

	public void setEmail(String email)
	{
		this.email.sendKeys(email);
	}

	public void setTelephone(String telephone)
	{
		this.telephone.sendKeys(telephone);
	}

	public void setPassword(String password)
	{
		this.password.sendKeys(password);
	}

	public void setConfirmPassword(String confirmpassword)
	{
		this.confirmpassword.sendKeys(confirmpassword);
	}

	public void click_Subscribe()
	{
		subscribe_yes.click();
	}

	public void click_agree()
	{
		agree_check_box.click();
	}

	public void click_continue()
	{
	     continue_btn.click();
	}

	public String getmsg()
	{
		try {
		return(msg_after_registration.getText());
		}
		catch(Exception e)
		{
			return(e.getMessage());
		}
	}

}
