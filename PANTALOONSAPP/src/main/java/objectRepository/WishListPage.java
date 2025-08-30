package objectRepository;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import genericUtility.WebDriverUtility;

public class WishListPage {

	public WebDriver driver;

	public WishListPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//p[text()='Bed Sheet Sets']")
	private WebElement productInWishlist;

	@FindBy(xpath = "//li[text()='Queen']")
	private WebElement queenBtn;

	@FindBy(xpath = "//button[text()='MOVE TO BAG']")
	private WebElement BagBtnInWishList;

	@FindBy(xpath = "//p[text()='Bed Sheet Sets']")
	private WebElement assertionproduct;

	public WebElement getAssertionproduct() {
		return assertionproduct;
	}

	public WebElement getProductInWishlist() {
		return productInWishlist;
	}

	public WebElement getQueenBtn() {
		return queenBtn;
	}

	public WebElement getBagBtnInWishList() {
		return BagBtnInWishList;
	}

	public void wishList() {
		WebDriverUtility wutil = new WebDriverUtility();
		wutil.moveToElement(driver, productInWishlist);
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].click();", queenBtn);

	}

}
