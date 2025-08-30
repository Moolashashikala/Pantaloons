package objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class MyAccountPage {

	public WebDriver driver;

	public MyAccountPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//span[text()='WISHLIST']")
	private WebElement wishlistInAccount;

	@FindBy(xpath = "//span[text()='ADDRESSES']")
	private WebElement addressBtn;

	@FindBy(xpath = "//button[text()='Add Address']")
	private WebElement addAddressBtn;

	@FindBy(xpath = "//span[text()='Office']")
	private WebElement officeBtn;

	@FindBy(name = "defaultVal")
	private WebElement defaultCheckBox;

	@FindBy(xpath = "//button[text()='Ship to this Address']")
	private WebElement newShipAddBtn;

	@FindBy(xpath = "//span[contains(text(),'Address1 should be a string with 5 to 80')]")
	private WebElement warningMsgForAddress;

	public WebElement getLogoutBtn() {
		return logoutBtn;
	}

	@FindBy(xpath = "//button[text()='LOGOUT']")
	private WebElement logoutBtn;

	public WebElement getWishlistInAccount() {
		return wishlistInAccount;
	}

	public WebElement getWarningMsgForAddress() {
		return warningMsgForAddress;
	}

	public WebElement getOfficeBtn() {
		return officeBtn;
	}

	public WebElement getDefaultCheckBox() {
		return defaultCheckBox;
	}

	public WebElement getNewShipAddBtn() {
		return newShipAddBtn;
	}

	public WebElement getAddressBtn() {
		return addressBtn;
	}

	public WebElement getAddAddressBtn() {
		return addAddressBtn;
	}

}
