package objectRepository;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import genericUtility.WebDriverUtility;

public class NewProductDetails {
	public WebDriver driver;

	public NewProductDetails(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//span[text()='HOME & LIVING']")
	private WebElement brands;

	@FindBy(xpath = "//a[@title='Decorative Essentials']")
	private WebElement decoritems;

	@FindBy(xpath = "//img[@alt='Silver Iron Home Decor Glass']")
	private WebElement silverproduct;

	@FindBy(xpath = "//div[text()='QUICK VIEW']")
	private WebElement quickView;

	@FindBy(xpath = "//span[@class='Quantity_plus__Gx9LE']")
	private WebElement qtyIncrease;

	@FindBy(xpath = "//button[text()='ADD TO BAG']")
	private WebElement bagBtn;

	@FindBy(xpath = "//button[text()='GO TO BAG']")
	private WebElement goToBagBtn;

	@FindBy(xpath = "//button[text()='CHECKOUT']")
	private WebElement checkOutBtn;

	public WebElement getGoToBagBtn() {
		return goToBagBtn;
	}

	public WebElement getCheckOutBtn() {
		return checkOutBtn;
	}

	public WebElement getQtyIncrease() {
		return qtyIncrease;
	}

	public WebElement getBagBtn() {
		return bagBtn;
	}

	public WebElement getBrands() {
		return brands;
	}

	public WebElement getDecoritems() {
		return decoritems;
	}

	public WebElement getSilverproduct() {
		return silverproduct;
	}

	public WebElement getQuickView() {
		return quickView;
	}

	public void homeAndLivingCategory() throws InterruptedException {
		WebDriverUtility wutil = new WebDriverUtility();
		wutil.moveToElement(brands, driver);
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].click();", decoritems);

	}

	public void quickCategory() {
		WebDriverUtility wutil = new WebDriverUtility();
		wutil.moveToElement(silverproduct, driver);
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].click();", quickView);

	}

}
