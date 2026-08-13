package parallel;

import org.testng.Assert;

import Factory.DriverFactory;

import Pages.LoginPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;


public class LoginPageStepDef {
	private LoginPage loginpage= new LoginPage(DriverFactory.getDriver());
	private String title;
	
	
	@Given("user is on login page")
	public void user_is_on_login_page() {
		DriverFactory.getDriver().get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");

	  
	}

	@When("user gets the title of the page")
	public void user_gets_the_title_of_the_page() {
		title=loginpage.getLoginPageTitle();
		System.out.println("Login Page title is:"+title);
	   
	}

	@Then("Page title should be {string}")
	public void page_title_should_be(String expectedTitle) {
		title=loginpage.getLoginPageTitle();
		org.testng.Assert.assertEquals(title, expectedTitle); 
	}

	@Then("forgot password link is visible")
	public void forgot_password_link_is_visible() {
		Assert.assertTrue(loginpage.isForgottenPWDLinkExist());
	  
	}

	@When("user enters the username {string}")
	public void user_enters_the_username(String name) {
		loginpage.enterUserName(name);	  
	}

	@When("user enters the password {string}")
	public void user_enters_the_password(String pass) {
		loginpage.enterPassword(pass);	
	}

	@When("user clicks on the login button")
	public void user_clicks_on_the_login_button() {
		loginpage.clickOnLoginBtn();
	  
	}



}
