package stepDef;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageFactory.LogIn_PageFactory;

public class LoginStep_PF {
	
	WebDriver driver;
	LogIn_PageFactory objPF;
	
	@Given("user navigate to the login page") 
	public void user_navigate_to_the_login_page() throws InterruptedException {
		driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        Thread.sleep(3000);
        objPF = new LogIn_PageFactory(driver);
        
    }	  

	@When("^user enter (.*) and (.*)$")
	public void user_enter_username_and_password(String Username, String Password) throws InterruptedException {
		
		objPF.enterUsername(Username);
		objPF.enterPassword(Password);
		Thread.sleep(3000);
	}

	@And("user click on the Login button")
	public void user_click_on_the_login_button() throws InterruptedException {
		objPF.ClickLogIn();
		Thread.sleep(3000);
	}

	@Then("user login successfully")
	public void user_login_successfully() throws InterruptedException {
		 try {
	            Assert.assertTrue(objPF.isDashboardVisible());
	        } catch (Exception e) {
	            System.out.println("Login failed or dashboard not visible");
	        }
		 Thread.sleep(3000);
	    
	}

	@And("user close the browser")
	public void user_close_the_browser() {
	   driver.close();
	   driver.quit();
	}

}
