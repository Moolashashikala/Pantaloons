package objectRepository;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class StoreLocatorPage {

	public WebDriver driver;

	public StoreLocatorPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(id = "outlined-basic")
	private WebElement cityNameTF;

	@FindBy(xpath = "//button[text()='SEARCH']")
	private WebElement searchBtn;

	@FindBy(xpath = "//div//h6")
	private List<WebElement> storeAreas;

	@FindBy(xpath = "//div//p")
	private List<WebElement> storeAddresses;

	public List<WebElement> getStoreAreas() {
		return storeAreas;
	}

	public List<WebElement> getStoreAddresses() {
		return storeAddresses;
	}

	public WebElement getCityNameTF() {
		return cityNameTF;
	}

	public WebElement getSearchBtn() {
		return searchBtn;
	}

}
