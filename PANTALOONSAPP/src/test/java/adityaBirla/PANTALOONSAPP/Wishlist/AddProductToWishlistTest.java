package adityaBirla.PANTALOONSAPP.Wishlist;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;
import baseClassUtility.BaseClassForLoginLogOut;
import genericUtility.ExcelUtility;
import genericUtility.WebDriverUtility;
import objectRepository.HomePage;
import objectRepository.NewProductDetails;
import objectRepository.ProductPage;
import objectRepository.ProductsDetailsPage;
import objectRepository.WishListPage;
//@Listeners(listenersUtility.ListenersImplementationClass2.class)
public class AddProductToWishlistTest extends BaseClassForLoginLogOut {
	@Test
	public void addProductToWishlistTest() throws InterruptedException, EncryptedDocumentException, IOException {

		ExcelUtility eutil = new ExcelUtility();
		WebDriverUtility wutil = new WebDriverUtility();
		HomePage home = new HomePage(driver);
		wutil.waitToElementClickable(driver, home.getSearchBtn());
		Thread.sleep(3000);
		String searchproduct = eutil.readDataFromExcelFile("products", 1, 0);
		home.getSearchBtn().sendKeys(searchproduct, Keys.ENTER);

		NewProductDetails product = new NewProductDetails(driver);
		ProductsDetailsPage details = new ProductsDetailsPage(driver);

		ProductPage productpage = new ProductPage(driver);

		wutil.scrollBy(driver, 0, 600);
		productpage.getBrandBtn().click();

		// Select multiple brands
		List<String> brands = Arrays.asList("LIVING SCAPES", "Anaqa");

		for (String brand : brands) {
			List<WebElement> brandElements = driver
					.findElements(By.xpath("//div[p[contains(normalize-space(),'" + brand + "')]]"));

			if (!brandElements.isEmpty()) {
				brandElements.get(0).click();
				Reporter.log(("Selected brand: " + brand));
			} else {
				Reporter.log(("Brand not found: " + brand));
			}
		}

		wutil.moveToElement(driver, details.getHeartIcon());

		Thread.sleep(5000);
		home.getWishlistIcon().click();
		// validation
		WishListPage wishlist = new WishListPage(driver);

		String expectedValue = "Bed Sheet Sets";
		String actualValue = wishlist.getAssertionproduct().getText();
		Assert.assertEquals(actualValue, expectedValue);
		Reporter.log("Product Validated successfully", true);

	}
}
