package pageFactory;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LogIn_PageFactory {
	
	WebDriver driver;
	
	public LogIn_PageFactory(WebDriver driver) {
		
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	
	
	@FindBy(name="username")
	WebElement user_username;
	
	@FindBy(xpath="//*[@name='password']")
	WebElement pass_Password;
	
	@FindBy(xpath="//*[@class='oxd-button oxd-button--medium oxd-button--main orangehrm-login-button']")
	WebElement btn_login;
	
	 @FindBy(xpath = "(//*[text()='Dashboard'])[2]")
	    WebElement dashboardLabel;
	
	

	public void enterUsername(String Username) {
		user_username.sendKeys(Username);
	}
	
	public void enterPassword(String Password) {
		pass_Password.sendKeys(Password);
	}
	
	public void ClickLogIn() {
		btn_login.click();
	}
	
	public boolean isDashboardVisible() {
        return dashboardLabel.isDisplayed();
    }
	
	

	// Xpath- //*[@name='username'] 
	// - //*[@name='password']
	// - //*[@class='oxd-button oxd-button--medium oxd-button--main orangehrm-login-button']
	
	
	//What is page factory? 
	// Page factory is repository/storage where we store/keep all the web elements 
	// Why ?
	// Because it easy to maintain, all the web elements will be stored in one page 
	// easy to reusable
	// We can implement Java Contractor to revoke or call the data automatically 

}
