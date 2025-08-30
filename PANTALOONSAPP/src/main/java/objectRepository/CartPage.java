package objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CartPage {
	public WebDriver driver;

	public CartPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	// checkout the product
	@FindBy(xpath = "//button[text()='CHECKOUT']")
	private WebElement checkoutBtn;

	@FindBy(xpath = "(//select[@class='MuiNativeSelect-select MuiNativeSelect-standard MuiInputBase-input MuiInput-input css-mzi2oq'])[2]")
	private WebElement quantityDropdown;

	@FindBy(xpath = "//div[text()='APPLY COUPON']")
	private WebElement couponBtn;

	@FindBy(xpath = "//input[@placeholder='Enter Coupon Code']")
	private WebElement enterCouponCode;

	@FindBy(xpath = "//button[text()='APPLY']")
	private WebElement applyBtn;

	@FindBy(xpath = "//div[text()='Sorry, this coupon code is not valid']")
	private WebElement errormsg;

	public WebElement getErrormsg() {
		return errormsg;
	}

	public void setErrormsg(WebElement errormsg) {
		this.errormsg = errormsg;
	}

	public WebDriver getDriver() {
		return driver;
	}

	public WebElement getCouponBtn() {
		return couponBtn;
	}

	public WebElement getEnterCouponCode() {
		return enterCouponCode;
	}

	public WebElement getApplyBtn() {
		return applyBtn;
	}

	public WebElement getCheckoutBtn() {
		return checkoutBtn;
	}

	public WebElement getQuantityDropdown() {
		return quantityDropdown;
	}

}
