package Pages;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class AccountPage {

	private WebDriver driver;
	private By links = By.cssSelector("aside#column-right a");

	public AccountPage(WebDriver driver) {
		this.driver = driver;

	}

	public String getAccountsPageTitle() {
		return driver.getTitle();

	}

	public int getAccountLinksCount() {
		return driver.findElements(links).size();
	}

	public List<String> getAccountPageLinkList() {

		List<String> accountList = new ArrayList<>();
		List<WebElement> linksList = driver.findElements(links);
		for (WebElement link : linksList) {
			String text = link.getText();
			String href = link.getAttribute("href");
			System.out.println("Text is:" + text + "href:" + href);
			accountList.add(text);
		}

		return accountList;
	}

}
