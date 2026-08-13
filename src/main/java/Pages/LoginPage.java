package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {

	private WebDriver driver;

	private By username = By.id("input-email");
	private By password = By.id("input-password");
	private By loginButton = By.xpath("//input[@type='submit']");
	private By forgotPwdLink = By.linkText("Forgotten Password");

	// 2. Constructor of the page class

	public LoginPage(WebDriver driver) {
		this.driver = driver;

	}
	// 3. page.actions:

	public String getLoginPageTitle() {
		return driver.getTitle();
	}

	public boolean isForgottenPWDLinkExist() {
		return driver.findElement(forgotPwdLink).isDisplayed();
	}

	public void enterUserName(String name) {
		driver.findElement(username).sendKeys(name);
	}

	public void enterPassword(String pwd) {
		driver.findElement(password).sendKeys(pwd);
	}

	public void clickOnLoginBtn() {
		driver.findElement(loginButton).click();

	}

	public AccountPage doLogin(String name, String pass) {
		enterUserName(name);
		enterPassword(pass);
		clickOnLoginBtn();
		return new AccountPage(driver);

	}
}
