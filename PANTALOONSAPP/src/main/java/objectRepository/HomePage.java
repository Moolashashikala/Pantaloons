package objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
	public WebDriver driver;

	public HomePage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//a[@title='My Account']")
	private WebElement accountIcon;

	@FindBy(xpath = "//input[@type='checkbox']")
	private WebElement enableBtn;

	@FindBy(xpath = "//a[@title='Wishlist']")
	private WebElement wishlistIcon;

	@FindBy(xpath = "//a[@title='Cart']")
	private WebElement cartIcon;

	@FindBy(xpath = "//input[@placeholder='Search']")
	private WebElement searchBtn;

	@FindBy(linkText = "STORE LOCATOR")
	private WebElement storeLocatorBtn;

	@FindBy(linkText = "CONTACT")
	private WebElement contactBtn;

	@FindBy(xpath = "//img[@title='logoIcon']")
	private WebElement appIcon;

	public WebElement getAppIcon() {
		return appIcon;
	}

	public void setAppIcon(WebElement appIcon) {
		this.appIcon = appIcon;
	}

	public WebElement getAccountIcon() {
		return accountIcon;
	}

	public WebElement getEnableBtn() {
		return enableBtn;
	}

	public WebElement getWishlistIcon() {
		return wishlistIcon;
	}

	public WebElement getCartIcon() {
		return cartIcon;
	}

	public WebElement getSearchBtn() {
		return searchBtn;
	}

	public WebElement getStoreLocatorBtn() {
		return storeLocatorBtn;
	}

	public WebElement getContactBtn() {
		return contactBtn;
	}

}
