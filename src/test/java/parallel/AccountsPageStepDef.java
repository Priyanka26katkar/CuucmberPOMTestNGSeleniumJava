package parallel;

import java.util.List;

import java.util.Map;

import org.testng.Assert;

import Factory.DriverFactory;
import Pages.AccountPage;
import Pages.LoginPage;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;

public class AccountsPageStepDef {
	
	//add git files
	
	private LoginPage loginpage= new LoginPage(DriverFactory.getDriver());
	private AccountPage accountpage;

	@Given("User is logged in to Application")
	public void user_is_logged_in_to_application(DataTable table) throws InterruptedException {
		
		List<Map<String, String>> credList = table.asMaps();
		String uname=credList.get(0).get("Username");
		String pass=credList.get(0).get("Password");
		DriverFactory.getDriver().get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		Thread.sleep(5000);
		accountpage=loginpage.doLogin(uname, pass);

	}

	@Given("user is on accounts page")
	public void user_is_on_accounts_page() {
		
		System.out.println("title of the page:"+accountpage.getAccountsPageTitle());

	}

	@Then("user gets the account section details")
	public void user_gets_the_account_section_details(DataTable table) {
		
		List<String> expectedList=table.asList();
		System.out.println("List from feature file:"+expectedList);
		List<String> actualList=accountpage.getAccountPageLinkList();
		
		System.out.println("List from xpath file:"+actualList);
		
		Assert.assertTrue(expectedList.containsAll(actualList));
		
		
	

	}

	@Then("account section count should be {int}")
	public void account_section_count_should_be(int size) {
		int count=accountpage.getAccountLinksCount();
		System.out.println("Total no of links are="+count);
		Assert.assertEquals(size, count);

	}

}
