package objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CheckOutPage {

	public WebDriver driver;

	public CheckOutPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//p[text()='Add new address']")
	private WebElement addressBtn;

	@FindBy(name = "postcode")
	private WebElement pincodeTF;

	@FindBy(name = "building")
	private WebElement houseNoTF;

	@FindBy(xpath = "//button[text()='Ship to this Address']")
	private WebElement saveBtn;

	public WebElement getAddressBtn() {
		return addressBtn;
	}

	public WebElement getPincodeTF() {
		return pincodeTF;
	}

	public WebElement getHouseNoTF() {
		return houseNoTF;
	}

	public WebElement getSaveBtn() {
		return saveBtn;
	}
}
