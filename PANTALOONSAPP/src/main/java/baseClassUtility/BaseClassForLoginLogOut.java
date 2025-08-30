package baseClassUtility;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

import genericUtility.PropertiesUtility;
import genericUtility.WebDriverUtility;
import objectRepository.HomePage;
import objectRepository.LoginPage;
import objectRepository.SelectTheStore;

public class BaseClassForLoginLogOut {
	
	public WebDriver driver;
	public static WebDriver sDriver;
	PropertiesUtility putil = new PropertiesUtility();
	WebDriverUtility wutil = new WebDriverUtility();
	
	
     @BeforeSuite
     public void configBS() {
    	 Reporter.log("Database connectivity",true);
     }
     @AfterSuite
     public void configAS() {
    	 Reporter.log("Database Disconnected",true);
     }
     @BeforeTest
     public void configBT() {
    	 Reporter.log("Pre-condition",true);
     }
     @AfterTest
     public void configAT() {
		Reporter.log("Post-condition",true);
	}
     @BeforeClass
     public void configBC() throws IOException {
    	
    	 String browser = putil.readDataFromPropertiesFile("Browser");
    	 
    	 if(browser.equalsIgnoreCase("chrome")) {
    		 driver = new ChromeDriver();
    	 }
    	 else if(browser.equalsIgnoreCase("edge")) {
    		 driver = new EdgeDriver();
    	 }
    	 else if(browser.equalsIgnoreCase("firefox")) {
    		 driver = new FirefoxDriver();
    	 }
    	 else {
    	 driver = new ChromeDriver();
    	 }
    	 driver.manage().window().maximize();
    	 wutil.waitForPageToLoad(driver);
    	 String URL = putil.readDataFromPropertiesFile("URL");
    	 driver.get(URL);
    	 Reporter.log("Successfully launched the browser",true);
    	 sDriver=driver;
     }
	@AfterClass
	public void configAC() {
		driver.quit();
	}
	@BeforeMethod
	public void congigBM() throws IOException, InterruptedException {
		
		
		HomePage home = new HomePage(driver);
        Thread.sleep(3000);
		wutil.waitToElementClickable(driver,home.getAccountIcon());
		home.getAccountIcon().click();
		
		String mobileNum = putil.readDataFromPropertiesFile("MobileNumber");
		
		LoginPage login = new LoginPage(driver);
		login.getMobilenNumTF().sendKeys(mobileNum);
		login.getGetOTPbtn().click();
//		Thread.sleep(5000);
		wutil.waitForPageToLoad(driver);
		login.getPantaloonsLink().click();
		home.getEnableBtn().click();
		Reporter.log("Successfully logged into Pantaloons",true);
		
	}
	@AfterMethod
	public void configAM() {
//		Reporter.log("Logout from Pantaloons",true);
	}

}
