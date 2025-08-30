package objectRepository;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import genericUtility.WebDriverUtility;

public class ProductsDetailsPage {

	public WebDriver driver;

	public ProductsDetailsPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	// bedsheet
	@FindBy(xpath = "//div[text()='Bed Sheet Sets']")
	private WebElement bedsheetName;

	@FindBy(xpath = "//p[text()='Bed Sheet Sets']")
	private WebElement wishlistProduct;

	@FindBy(xpath = "//p[text()='Queen']")
	private WebElement queenSizeBtn;

	@FindBy(linkText = "MOVE TO BAG")
	private WebElement wishlistBagBtn;

	@FindBy(xpath = "//div[text()='Bed Sheet Sets']/../..//button[@class='baseWishlistButton']")
	private WebElement heartIcon;

	public WebElement getWishlistProduct() {
		return wishlistProduct;
	}

	public WebElement getQueenSizeBtn() {
		return queenSizeBtn;
	}

	public WebElement getWishlistBagBtn() {
		return wishlistBagBtn;
	}

	public WebElement getBedsheetName() {
		return bedsheetName;
	}

	public WebElement getHeartIcon() {
		return heartIcon;
	}

	public void addToBag() {
		WebDriverUtility wutil = new WebDriverUtility();
		wutil.moveToElement(driver, wishlistProduct);
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].click();", wishlistBagBtn);

	}

}
