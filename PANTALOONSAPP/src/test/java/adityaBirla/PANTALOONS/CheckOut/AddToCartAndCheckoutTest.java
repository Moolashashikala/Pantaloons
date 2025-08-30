package adityaBirla.PANTALOONS.CheckOut;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import baseClassUtility.BaseClassForLoginLogOut;
import genericUtility.ExcelUtility;
import genericUtility.WebDriverUtility;
import objectRepository.CheckOutPage;
import objectRepository.NewProductDetails;
import objectRepository.ProductPage;

//@Listeners(listenersUtility.ListenersImplementationClass2.class)
public class AddToCartAndCheckoutTest extends BaseClassForLoginLogOut {

	@Test
	public void addToCartAndCheckoutTest() throws EncryptedDocumentException, IOException, InterruptedException {
		SoftAssert soft = new SoftAssert();
		WebDriverUtility wutil = new WebDriverUtility();
		ExcelUtility eutil = new ExcelUtility();

		NewProductDetails product = new NewProductDetails(driver);
		Thread.sleep(2000);
		product.homeAndLivingCategory();

		wutil.scrollBy(driver, 0, 500);
		Thread.sleep(3000);
		product.quickCategory();
		product.getQtyIncrease().click();
		product.getBagBtn().click();
		product.getGoToBagBtn().click();

		// Validation for cart page
		ProductPage ppage = new ProductPage(driver);
		String actualValue = ppage.getProductForContact().getText();
		String expectedValue = "Silver Iron Home Decor Glass";
		soft.assertEquals(actualValue, expectedValue);

		product.getCheckOutBtn().click();

		double pin = eutil.readDataFromExcelFileinNumeric("Address", 1, 1);
		String houseNo = eutil.readDataFromExcelFile("Address", 2, 1);

		CheckOutPage checkout = new CheckOutPage(driver);
		checkout.getAddressBtn().click();
		checkout.getPincodeTF().sendKeys(String.valueOf((long) pin));
		Thread.sleep(5000);
		checkout.getHouseNoTF().sendKeys(houseNo);
		checkout.getSaveBtn().click();

		soft.assertAll();

	}

}
