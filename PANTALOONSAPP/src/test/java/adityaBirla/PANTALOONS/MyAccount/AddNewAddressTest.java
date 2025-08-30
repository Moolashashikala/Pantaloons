package adityaBirla.PANTALOONS.MyAccount;

import java.io.IOException;
import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import baseClassUtility.BaseClassForLoginLogOut;
import genericUtility.ExcelUtility;
import genericUtility.WebDriverUtility;
import objectRepository.CheckOutPage;
import objectRepository.HomePage;
import objectRepository.MyAccountPage;
//@Listeners(listenersUtility.ListenersImplementationClass2.class)
public class AddNewAddressTest extends BaseClassForLoginLogOut {
	@Test
	public void addNewAddressTest() throws EncryptedDocumentException, IOException, InterruptedException {
		SoftAssert soft = new SoftAssert();
		WebDriverUtility wutil = new WebDriverUtility();
		HomePage home = new HomePage(driver);
		wutil.waitToElementClickable(driver, home.getAccountIcon());
		Thread.sleep(3000);
		home.getAccountIcon().click();

		MyAccountPage account = new MyAccountPage(driver);
		account.getAddressBtn().click();
		account.getAddAddressBtn().click();

		ExcelUtility eutil = new ExcelUtility();
		double pin = eutil.readDataFromExcelFileinNumeric("Address", 1, 1);

		CheckOutPage checkout = new CheckOutPage(driver);

		checkout.getPincodeTF().sendKeys(String.valueOf((long) pin));
		Thread.sleep(3000);
		account.getOfficeBtn().click();
		account.getDefaultCheckBox().click();
		account.getNewShipAddBtn().click();
		account.getLogoutBtn().click();
		// Validation
		String actualValue = account.getWarningMsgForAddress().getText();
		String expectedValue = "Address Saved Successfully";
		soft.assertEquals(actualValue, expectedValue);
		soft.assertAll();
	}
}
