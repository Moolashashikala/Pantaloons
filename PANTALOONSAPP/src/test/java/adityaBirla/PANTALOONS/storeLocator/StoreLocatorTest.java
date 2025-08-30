package adityaBirla.PANTALOONS.storeLocator;

import java.io.IOException;
import java.util.List;
import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.testng.Reporter;
import org.testng.annotations.Test;
import baseClassUtility.BaseClass;
import genericUtility.ExcelUtility;
import objectRepository.HomePage;
import objectRepository.StoreLocatorPage;
//@Listeners(listenersUtility.ListenersImplementationClass.class)
public class StoreLocatorTest extends BaseClass {
	@Test
	public void toLocateOfflineStoresTest() throws InterruptedException, EncryptedDocumentException, IOException {
		ExcelUtility eutil = new ExcelUtility();
		HomePage home = new HomePage(driver);
		home.getStoreLocatorBtn().click();

		StoreLocatorPage store = new StoreLocatorPage(driver);
		store.getCityNameTF().sendKeys(Keys.CONTROL + "a");
		store.getCityNameTF().sendKeys(Keys.DELETE);
		String cityName = eutil.readDataFromExcelFile("products", 1, 2);
		store.getCityNameTF().sendKeys(cityName);
		store.getSearchBtn().click();

		List<WebElement> areas = store.getStoreAreas();
		List<WebElement> addresses = store.getStoreAddresses();

		for (int i = 0; i < areas.size(); i++) {
			Reporter.log(areas.get(i).getText() + " --> " + addresses.get(i).getText(), true);
		}

	}

}
