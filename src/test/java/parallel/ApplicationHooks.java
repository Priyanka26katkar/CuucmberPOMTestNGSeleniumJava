package parallel;

import java.util.Properties;


import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import Factory.DriverFactory;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import utilities.ConfigReader;

public class ApplicationHooks {
	
	private DriverFactory driverFactory;
	private WebDriver driver;
	private ConfigReader configReader;
	Properties prop;
	
	
	// read the browser name
	@Before(order=0)
	public void getBrowserProperty() {
		configReader = new ConfigReader();
		prop=configReader.init_prop();
		
		System.out.println("inside hooks browser prop="+prop);
		
	}

	@Before(order=1)
	public void launchBrowser() {
		String browserName=prop.getProperty("browser");
		System.out.println("inside hooks browser prop="+browserName);
		
		driverFactory = new DriverFactory();
		driver=driverFactory.init_driver(browserName);
		
	}
	
	@After(order=1)
	public void quitBrowser() {
		driver.quit();
		
	}
	
	@After(order=1)
	public void tearDown(Scenario scenario) {
		if(scenario.isFailed()) {
			String screenshotName=scenario.getName().replaceAll(" ", " ");
			byte[] sourcePath= ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
			scenario.attach(sourcePath, "image/png", screenshotName);
		}
		
		
	}
}
