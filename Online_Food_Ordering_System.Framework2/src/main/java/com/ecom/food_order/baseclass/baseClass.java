package com.ecom.food_order.baseclass;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import com.online_food_ordering_system.ecom.generic.fileutility.ExcelUtility;
import com.online_food_ordering_system.ecom.generic.fileutility.fileUtility;
import com.online_food_ordering_system.ecom.generic.webdriverutility.WebDriverUtility;
import com.online_food_ordering_system.ecom.ojectrepository.Homepage;
import com.online_food_ordering_system.ecom.ojectrepository.Loginpage;
/*Contains config methods 
 * @before & after suite,
 * @before & after class,
 * @before & after method. 
 */

public class baseClass {
	public fileUtility flib = new fileUtility();
	public ExcelUtility elib=new ExcelUtility();
	public WebDriverUtility wLib = new WebDriverUtility();
	public WebDriver driver = null;
	public static WebDriver sDriver = null;
	
	@BeforeSuite
	/*report configuration.
	 * */
	public void configBeforeSuite() {
		System.out.println("Connect to dB");//Re
	}

	@BeforeClass
	/*launch browser with data from properties.
	 * @param browser.
	 * */
	public void launchBrowser() throws Throwable {
		String BROWSER = flib.getdatafromproperties("browser");
		if (BROWSER.equals("chrome")) {
			driver = new ChromeDriver();
		} else if (BROWSER.equals("firefox")) {
			driver = new FirefoxDriver();
		} else if (BROWSER.equals("edge")) {
			driver = new EdgeDriver();
		} else {
			driver = new ChromeDriver();
		}
		sDriver=driver;
		driver.manage().window().maximize();
		//re
	}

	@BeforeMethod
	/*login into the web application using data fetched from a properties file.
	 * @param url ,the url of application.
	 * @param username, user's Username.
	 * @param password, user's password.

	 * */
	public void loginToApplication() throws Throwable {
		String URL = flib.getdatafromproperties("url");
		String USERNAME = flib.getdatafromproperties("username");
		String PASSWORD = flib.getdatafromproperties("password");
		driver.get(URL);
		
		Homepage hp = new Homepage(driver);
		hp.getLoginlink().click();
		Loginpage lp = new Loginpage(driver);
		lp.loginToApplication(USERNAME, PASSWORD);
		wLib.waitForPageLoad(driver);
	}

	@AfterMethod
	/*logout from the application
	 * */
	public void logoutFromApplication() {
		Homepage hp = new Homepage(driver);
		hp.getLogoutlink().click();
	}

	@AfterClass
	/*close the browser*/
	public void closeBrowser() {
		driver.close();
	}
	
	@AfterSuite
	/**/
	public void configAfterSuite() {
		System.out.println("Close dB");
	}
}
