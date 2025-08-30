package objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {

	public WebDriver driver;

	public LoginPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//input[contains(@placeholder,'Mobile')]")
	private WebElement mobilenNumTF;

	@FindBy(xpath = "//div[@class='undefined app-size-button']")
	private WebElement getOTPbtn;

	@FindBy(linkText = "Pantaloons")
	private WebElement pantaloonsLink;

	public WebElement getPantaloonsLink() {
		return pantaloonsLink;
	}

	public WebElement getMobilenNumTF() {
		return mobilenNumTF;
	}

	public WebElement getGetOTPbtn() {
		return getOTPbtn;
	}

}
