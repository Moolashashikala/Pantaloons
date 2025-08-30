package adityaBirla.PANTALOONS.MyAccount;

import java.io.IOException;
import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import baseClassUtility.BaseClassForLoginLogOut;
import genericUtility.ExcelUtility;
import genericUtility.WebDriverUtility;
import objectRepository.CartPage;
import objectRepository.HomePage;
import objectRepository.MyAccountPage;
import objectRepository.WishListPage;
//@Listeners(listenersUtility.ListenersImplementationClass2.class)
public class ApplyCouponForProductTest extends BaseClassForLoginLogOut {
	@Test
	public void wishlistToCartThroughAccount() throws InterruptedException, EncryptedDocumentException, IOException {

		SoftAssert soft = new SoftAssert();
		WebDriverUtility wutil = new WebDriverUtility();
		ExcelUtility eutil = new ExcelUtility();
		HomePage home = new HomePage(driver);

		wutil.waitToElementClickable(driver, home.getAccountIcon());
		Thread.sleep(3000);
		home.getAccountIcon().click();

		MyAccountPage account = new MyAccountPage(driver);
		account.getWishlistInAccount().click();

		WishListPage wishlist = new WishListPage(driver);
		wishlist.wishList();
		wishlist.getBagBtnInWishList().click();

		driver.navigate().refresh();
		wutil.waitToElementClickable(driver, home.getCartIcon());
		home.getCartIcon().click();
		wutil.waitForPageToLoad(driver);

		CartPage cart = new CartPage(driver);
		wutil.waitToElementClickable(driver, cart.getQuantityDropdown());
//		Thread.sleep(3000);

		WebElement qty = cart.getQuantityDropdown();
		qty.click();
		wutil.selectByValue(qty, "2");

		cart.getCouponBtn().click();
		Thread.sleep(3000);

		double code = eutil.readDataFromExcelFileinNumeric("products", 1, 1);
		cart.getEnterCouponCode().sendKeys(String.valueOf((long) code));
		cart.getApplyBtn().click();

		// Validation
		String actual = cart.getErrormsg().getText();
		String expected = "Coupon Applied Successfully";
		soft.assertEquals(actual, expected);
		soft.assertAll();
	}

}
