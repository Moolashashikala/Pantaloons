package objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProductPage {

	public WebDriver driver;

	public ProductPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	// mouse over and browse the products
	@FindBy(xpath = "//p[text()='Brand']")
	private WebElement brandBtn;

	@FindBy(xpath = "(//input[@type='checkbox'])[3]")
	private WebElement brandCheckBox;

	// select the product browsing by search bar
	// sorting
	@FindBy(xpath = "//select[@class='MuiNativeSelect-select MuiNativeSelect-standard MuiInputBase-input MuiInput-input css-mzi2oq']")
	private WebElement sortByBtn;

	// product for contact support
	@FindBy(xpath = "//div[text()='Silver Iron Home Decor Glass']")
	private WebElement productForContact;

	public WebElement getProductForContact() {
		return productForContact;
	}

	public WebElement getSortByBtn() {
		return sortByBtn;
	}

	public WebElement getBrandBtn() {
		return brandBtn;
	}

	public WebElement getBrandCheckBox() {
		return brandCheckBox;
	}

}
