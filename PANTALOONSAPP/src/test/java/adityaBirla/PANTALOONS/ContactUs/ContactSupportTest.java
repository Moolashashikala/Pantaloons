package adityaBirla.PANTALOONS.ContactUs;

import java.io.IOException;
import java.util.Set;
import org.apache.poi.EncryptedDocumentException;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import baseClassUtility.BaseClass;
import genericUtility.ExcelUtility;
import genericUtility.WebDriverUtility;
import objectRepository.ContactUsPage;
import objectRepository.HomePage;
import objectRepository.NewProductDetails;
import objectRepository.ProductPage;

//@Listeners(listenersUtility.ListenersImplementationClass.class)
public class ContactSupportTest extends BaseClass {
	@Test
	public void contactSupportTest() throws EncryptedDocumentException, IOException, InterruptedException {

		SoftAssert soft = new SoftAssert();
		HomePage home = new HomePage(driver);
		NewProductDetails product = new NewProductDetails(driver);
		product.homeAndLivingCategory();
		WebDriverUtility wutil = new WebDriverUtility();
		ProductPage ppage = new ProductPage(driver);
		wutil.scrollBy(driver, 0, 500);

		String productName = ppage.getProductForContact().getText();

		wutil.waitForPageToLoad(driver);
		home.getAppIcon().click();
		home.getContactBtn().click();

		ExcelUtility eutil = new ExcelUtility();

		String name = eutil.readDataFromExcelFile("contactUs", 1, 1);
		long phnNo = eutil.readDataFromExcelFileinNumeric("contactUs", 2, 1);
		String email = eutil.readDataFromExcelFile("contactUs", 3, 1);
		String message = eutil.readDataFromExcelFile("contactUs", 4, 1);

		ContactUsPage contact = new ContactUsPage(driver);

		String parentWindow = driver.getWindowHandle();
		Set<String> childIds = driver.getWindowHandles();
		wutil.switchToNewWindow(driver, parentWindow, childIds);
		wutil.scrollBy(driver, 0, 700);

		contact.getNameTF().sendKeys(name);
		contact.getPhnNoTF().sendKeys(String.valueOf(phnNo)); // Converts any primitive type (long, int, double) into a
																// String.
		contact.getEmailTF().sendKeys(email);
		contact.getIssuedropdown().click();

		wutil.selectByVisibleText(contact.getIssuedropdown(), "Ordering the product");
		contact.getMessageTF().sendKeys(message);
		contact.getSubmitBtn().click();

		String confirmationMessage = contact.getConfirmationMsg().getText();

		Reporter.log("Contact form submitted for product: " + productName + " | Confirmation: " + confirmationMessage,
				true);

		// Validation for confirmation message
		String expectedValue = "Form Submitted Successfuly";
		String actualValue = contact.getConfirmationMsg().getText();
		Assert.assertEquals(expectedValue, actualValue);
		soft.assertAll();

	}

}
