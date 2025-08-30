package objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SelectTheStore {

	public WebDriver driver;

	public SelectTheStore(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//img[@title='Store Mode Icon']")
	private WebElement locatorIcon;

	@FindBy(xpath = "//strong[text()='UTTRAHALLI']")
	private WebElement radioBtn;

	@FindBy(xpath = "//div[text()='PROCEED']")
	private WebElement proceedBtn;

	@FindBy(xpath = "//div[@class='storemode_close-icon__rk5Jz']")
	private WebElement crossIcon;

	public WebElement getLocatorIcon() {
		return locatorIcon;
	}

	public WebElement getRadioBtn() {
		return radioBtn;
	}

	public WebElement getProceedBtn() {
		return proceedBtn;
	}

	public WebElement getCrossIcon() {
		return crossIcon;
	}

}
